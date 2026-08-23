package com.shmbles.web.components

import androidx.compose.runtime.*
import com.shmbles.web.models.Language
import com.shmbles.web.models.LocalLanguage
import com.shmbles.web.models.Theme
import com.shmbles.web.util.Constants.FONT_DISPLAY
import com.shmbles.web.util.Constants.FONT_FAMILY
import com.varabyte.kobweb.compose.css.Cursor
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.foundation.layout.Box
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.foundation.layout.Row
import com.varabyte.kobweb.compose.ui.Alignment
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.styleModifier
import com.varabyte.kobweb.compose.ui.toAttrs
import kotlinx.browser.document
import kotlinx.browser.window
import kotlinx.coroutines.delay
import org.jetbrains.compose.web.css.px
import org.w3c.dom.events.EventListener

@Composable
fun AchievementToast() {
    val lang = LocalLanguage.current
    var unlocked by remember { mutableStateOf(false) }
    var visible by remember { mutableStateOf(false) }

    DisposableEffect(Unit) {
        val check = {
            if (!unlocked) {
                val docEl = document.documentElement
                val scrollTop = window.scrollY.takeIf { it > 0.0 } ?: (docEl?.scrollTop ?: 0.0)
                val maxScroll = ((docEl?.scrollHeight ?: 0) - window.innerHeight).toDouble()
                if (maxScroll > 200.0 && (scrollTop / maxScroll) >= 0.92) {
                    unlocked = true
                    visible = true
                }
            }
        }
        val listener = EventListener { check() }
        window.addEventListener("scroll", listener)
        onDispose {
            window.removeEventListener("scroll", listener)
        }
    }

    LaunchedEffect(visible) {
        if (visible) {
            delay(5500)
            visible = false
        }
    }

    if (!visible) return

    Row(
        modifier = Modifier
            .padding(leftRight = 16.px, topBottom = 12.px)
            .gap(12.px)
            .cursor(Cursor.Pointer)
            .ariaLabel("Achievement Unlocked notification")
            .styleModifier {
                property("position", "fixed")
                property("bottom", "24px")
                property("left", "24px")
                property("z-index", "99998")
                property("max-width", "320px")
                property("background", "linear-gradient(180deg, rgba(29,34,43,0.98) 0%, rgba(15,17,21,0.99) 100%)")
                property("border", "1px solid #C8A258")
                property("box-shadow", "0 12px 32px rgba(0, 0, 0, 0.7), 0 0 18px rgba(200, 162, 88, 0.25)")
            }
            .onClick { visible = false },
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(36.px)
                .backgroundColor(Theme.ObsidianTrack.rgb)
                .styleModifier {
                    property("border", "1px solid #C8A258")
                    property("flex-shrink", "0")
                },
            contentAlignment = Alignment.Center
        ) {
            org.jetbrains.compose.web.dom.Span(
                attrs = Modifier.fontSize(16.px).toAttrs()
            ) {
                org.jetbrains.compose.web.dom.Text("🏆")
            }
        }
        Column {
            org.jetbrains.compose.web.dom.Span(
                attrs = Modifier
                    .fontFamily(FONT_DISPLAY)
                    .fontSize(12.px)
                    .fontWeight(FontWeight.Bold)
                    .color(Theme.Gold.rgb)
                    .styleModifier {
                        property("letter-spacing", "0.08em")
                        property("text-transform", "uppercase")
                    }
                    .toAttrs()
            ) {
                org.jetbrains.compose.web.dom.Text(
                    if (lang == Language.ES) "Logro Desbloqueado" else "Achievement Unlocked"
                )
            }
            org.jetbrains.compose.web.dom.Span(
                attrs = Modifier
                    .fontFamily(FONT_FAMILY)
                    .fontSize(13.px)
                    .color(Theme.Secondary.rgb)
                    .toAttrs()
            ) {
                org.jetbrains.compose.web.dom.Text(
                    if (lang == Language.ES) "Portafolio Explorado · +10 AP"
                    else "Scouted Andres's Portfolio · +10 AP"
                )
            }
        }
    }
}
