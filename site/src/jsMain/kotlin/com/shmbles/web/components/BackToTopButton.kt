package com.shmbles.web.components

import androidx.compose.runtime.*
import com.shmbles.web.models.Theme
import com.varabyte.kobweb.compose.css.Cursor
import com.varabyte.kobweb.compose.foundation.layout.Box
import com.varabyte.kobweb.compose.ui.Alignment
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.styleModifier
import com.varabyte.kobweb.silk.components.icons.fa.FaArrowUp
import com.varabyte.kobweb.silk.components.icons.fa.IconSize
import kotlinx.browser.document
import kotlinx.browser.window
import org.jetbrains.compose.web.css.LineStyle
import org.jetbrains.compose.web.css.px
import org.w3c.dom.events.EventListener

@Composable
fun BackToTopButton() {
    var isVisible by remember { mutableStateOf(false) }

    DisposableEffect(Unit) {
        val check = {
            val scrollY = window.scrollY.takeIf { it > 0.0 }
                ?: (document.documentElement?.scrollTop ?: document.body?.scrollTop ?: 0.0)
            isVisible = scrollY > 250.0
        }

        val listener = EventListener { check() }
        window.addEventListener("scroll", listener)
        check()

        onDispose {
            window.removeEventListener("scroll", listener)
        }
    }

    val scrollToTop = {
        window.asDynamic().scrollTo(js("{ top: 0, behavior: 'smooth' }"))
        Unit
    }

    Box(
        modifier = Modifier
            .size(48.px)
            .backgroundColor(Theme.Surface.rgb)
            .border(width = 1.px, style = LineStyle.Solid, color = Theme.Gold.rgb)
            .cursor(Cursor.Pointer)
            .ariaLabel("Fast travel to top")
            .role("button")
            .tabIndex(0)
            .styleModifier {
                property("position", "fixed")
                property("bottom", "28px")
                property("right", "28px")
                property("z-index", "99999")
                property("box-shadow", "0px 4px 18px rgba(0, 167, 142, 0.35), inset 0 1px 0 rgba(200,162,88,0.25)")
                property("transition", "opacity 300ms ease, transform 300ms ease, visibility 300ms ease")
                if (isVisible) {
                    property("opacity", "1")
                    property("visibility", "visible")
                    property("transform", "scale(1)")
                    property("pointer-events", "auto")
                } else {
                    property("opacity", "0")
                    property("visibility", "hidden")
                    property("transform", "scale(0.75)")
                    property("pointer-events", "none")
                }
            }
            .onClick { scrollToTop() }
            .onKeyDown { event ->
                if (event.key == "Enter" || event.key == " ") {
                    event.preventDefault()
                    scrollToTop()
                }
            },
        contentAlignment = Alignment.Center
    ) {
        FaArrowUp(
            modifier = Modifier.color(Theme.Gold.rgb),
            size = IconSize.SM
        )
    }
}
