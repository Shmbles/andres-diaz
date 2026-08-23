package com.shmbles.web.components

import androidx.compose.runtime.*
import com.varabyte.kobweb.compose.foundation.layout.Box
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.fillMaxWidth
import com.varabyte.kobweb.compose.ui.modifiers.height
import com.varabyte.kobweb.compose.ui.modifiers.width
import com.varabyte.kobweb.compose.ui.styleModifier
import kotlinx.browser.document
import kotlinx.browser.window
import org.jetbrains.compose.web.css.percent
import org.jetbrains.compose.web.css.px
import org.w3c.dom.events.EventListener

@Composable
fun ExplorationXpBar() {
    var scrollPercent by remember { mutableStateOf(0.0) }

    DisposableEffect(Unit) {
        val update = {
            val docEl = document.documentElement
            val scrollTop = window.scrollY.takeIf { it > 0.0 } ?: (docEl?.scrollTop ?: 0.0)
            val maxScroll = ((docEl?.scrollHeight ?: 0) - window.innerHeight).toDouble()
            scrollPercent = if (maxScroll > 0.0) ((scrollTop / maxScroll) * 100.0).coerceIn(0.0, 100.0) else 0.0
        }

        val listener = EventListener { update() }
        window.addEventListener("scroll", listener)
        update()

        onDispose {
            window.removeEventListener("scroll", listener)
        }
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(3.px)
            .styleModifier {
                property("position", "fixed")
                property("top", "0")
                property("left", "0")
                property("z-index", "100000")
                property("background-color", "rgba(10, 12, 16, 0.85)")
                property("pointer-events", "none")
            }
    ) {
        Box(
            modifier = Modifier
                .width(scrollPercent.percent)
                .height(3.px)
                .styleModifier {
                    property("background", "linear-gradient(90deg, #B8292F 0%, #C8A258 55%, #00A78E 100%)")
                    property("box-shadow", "0 0 8px rgba(0, 167, 142, 0.5)")
                    property("transition", "width 80ms linear")
                }
        )
    }
}
