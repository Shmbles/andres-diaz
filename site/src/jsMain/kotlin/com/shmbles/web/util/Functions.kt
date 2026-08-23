package com.shmbles.web.util

import androidx.compose.runtime.*
import com.varabyte.kobweb.compose.css.Transition
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.opacity
import com.varabyte.kobweb.compose.ui.modifiers.transition
import com.varabyte.kobweb.compose.ui.styleModifier
import kotlinx.browser.document
import kotlinx.browser.window
import kotlinx.coroutines.delay
import org.jetbrains.compose.web.css.ms
import org.jetbrains.compose.web.css.percent
import org.w3c.dom.Element
import org.w3c.dom.events.EventListener

private external class IntersectionObserver(
    callback: (Array<dynamic>, IntersectionObserver) -> Unit,
    options: dynamic = definedExternally
) {
    fun observe(target: Element)
    fun disconnect()
}

fun prefersReducedMotion(): Boolean {
    return try {
        js("Boolean(window.matchMedia && window.matchMedia('(prefers-reduced-motion: reduce)').matches)") as Boolean
    } catch (_: Throwable) {
        false
    }
}

fun Modifier.scrollReveal(visible: Boolean): Modifier {
    if (prefersReducedMotion()) {
        return this.opacity(100.percent)
    }
    return this
        .opacity(if (visible) 100.percent else 0.percent)
        .transition(Transition.of(property = "opacity", duration = 450.ms))
        .styleModifier {
            property("transform", if (visible) "translateY(0px)" else "translateY(14px)")
            property("transition", "opacity 450ms ease, transform 450ms ease")
        }
}

@Composable
fun ObserveViewportEntered(
    sectionId: String,
    distanceFromTop: Double = 700.0,
    onViewportEntered: () -> Unit
) {
    var entered by remember(sectionId) { mutableStateOf(false) }

    DisposableEffect(sectionId) {
        if (prefersReducedMotion()) {
            if (!entered) {
                entered = true
                onViewportEntered()
            }
            onDispose {}
        } else {
            val el = document.getElementById(sectionId)
            if (el == null) {
                onDispose {}
            } else {
                val hasIntersectionObserver = js("typeof IntersectionObserver !== 'undefined'") as Boolean
                if (hasIntersectionObserver) {
                    val options = js("{ threshold: 0.01 }")
                    val observer = IntersectionObserver(
                        callback = { entries, obs ->
                            val isVisible = entries.any { it.isIntersecting == true }
                            if (isVisible && !entered) {
                                entered = true
                                onViewportEntered()
                                obs.disconnect()
                            }
                        },
                        options = options
                    )
                    observer.observe(el)
                    onDispose {
                        observer.disconnect()
                    }
                } else {
                    lateinit var listener: EventListener
                    fun check() {
                        val rect = el.getBoundingClientRect()
                        val threshold = (window.innerHeight * 0.92).coerceAtLeast(distanceFromTop)
                        if (rect.top < threshold && rect.bottom > 0 && !entered) {
                            entered = true
                            onViewportEntered()
                            window.removeEventListener("scroll", listener)
                        }
                    }
                    listener = EventListener { check() }
                    window.addEventListener("scroll", listener)
                    check()
                    onDispose {
                        window.removeEventListener("scroll", listener)
                    }
                }
            }
        }
    }
}

suspend fun animateNumbers(
    number: Int,
    delay: Long = 12L,
    onUpdate: (Int) -> Unit
) {
    (0..number).forEach {
        delay(delay)
        onUpdate(it)
    }
}
