package com.shmbles.web.components

import androidx.compose.runtime.*
import com.shmbles.web.models.LocalLanguage
import com.shmbles.web.models.Section
import com.shmbles.web.models.Theme
import com.shmbles.web.styles.NavigationItemStyle
import com.shmbles.web.util.Constants.FONT_DISPLAY
import com.varabyte.kobweb.compose.css.Cursor
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.css.TextDecorationLine
import com.varabyte.kobweb.compose.css.Transition
import com.varabyte.kobweb.compose.foundation.layout.Arrangement
import com.varabyte.kobweb.compose.foundation.layout.Box
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.foundation.layout.Row
import com.varabyte.kobweb.compose.ui.Alignment
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.graphics.Color.Companion.argb
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.styleModifier
import com.varabyte.kobweb.compose.ui.toAttrs
import com.varabyte.kobweb.navigation.OpenLinkStrategy
import com.varabyte.kobweb.silk.components.icons.fa.FaXmark
import com.varabyte.kobweb.silk.components.icons.fa.IconSize
import com.varabyte.kobweb.silk.components.navigation.Link
import com.varabyte.kobweb.silk.style.breakpoint.Breakpoint
import com.varabyte.kobweb.silk.style.toModifier
import com.varabyte.kobweb.silk.theme.breakpoint.rememberBreakpoint
import kotlinx.browser.document
import kotlinx.browser.window
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.jetbrains.compose.web.css.*
import org.jetbrains.compose.web.dom.Span
import org.jetbrains.compose.web.dom.Text
import org.w3c.dom.events.EventListener
import org.w3c.dom.events.KeyboardEvent

@Composable
fun OverflowMenu(
    onMenuClosed: () -> Unit,
    onToggleLanguage: () -> Unit = {}
) {
    val scope = rememberCoroutineScope()
    val breakpoint = rememberBreakpoint()
    val lang = LocalLanguage.current
    var translateX by remember { mutableStateOf((-100).percent) }
    var opacity by remember { mutableStateOf(0.percent) }

    fun closeMenu() {
        scope.launch {
            translateX = (-100).percent
            opacity = 0.percent
            delay(300)
            onMenuClosed()
        }
    }

    LaunchedEffect(Unit) {
        translateX = 0.percent
        opacity = 100.percent
    }

    DisposableEffect(Unit) {
        document.body?.style?.setProperty("overflow", "hidden")
        val keyListener = EventListener { event ->
            val keyEvent = event as? KeyboardEvent
            if (keyEvent?.key == "Escape") {
                closeMenu()
            }
        }
        window.addEventListener("keydown", keyListener)
        onDispose {
            document.body?.style?.removeProperty("overflow")
            window.removeEventListener("keydown", keyListener)
        }
    }

    LaunchedEffect(breakpoint) {
        if (breakpoint > Breakpoint.MD) {
            closeMenu()
        }
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.vh)
            .styleModifier {
                property("position", "fixed")
                property("top", "0")
                property("left", "0")
                property("z-index", "99999")
            }
            .opacity(opacity)
            .backgroundColor(argb(a = 0.72f, r = 0.0f, g = 0.0f, b = 0.0f))
            .transition(Transition.of(property = "opacity", duration = 300.ms))
            .onClick { closeMenu() }
    ) {
        Column(
            modifier = Modifier
                .fillMaxHeight()
                .padding(all = 28.px)
                .width(if (breakpoint < Breakpoint.MD) 78.percent else 35.percent)
                .backgroundColor(Theme.Surface.rgb)
                .styleModifier {
                    property("overflow-y", "auto")
                    property("border-right", "1px solid rgba(200,162,88,0.45)")
                    property("box-shadow", "6px 0px 28px rgba(0,0,0,0.6)")
                }
                .translateX(tx = translateX)
                .transition(Transition.of(property = "transform", duration = 300.ms))
                .onClick { it.stopPropagation() }
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .margin(bottom = 24.px)
                    .padding(bottom = 16.px)
                    .styleModifier {
                        property("border-bottom", "1px solid rgba(200,162,88,0.25)")
                    },
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    FaXmark(
                        modifier = Modifier
                            .id("close-menu-button")
                            .color(Theme.Gold.rgb)
                            .cursor(Cursor.Pointer)
                            .margin(right = 14.px)
                            .ariaLabel("Close navigation menu")
                            .role("button")
                            .tabIndex(0)
                            .onClick { closeMenu() },
                        size = IconSize.LG
                    )
                    Span(
                        attrs = Modifier
                            .fontFamily(FONT_DISPLAY)
                            .fontSize(15.px)
                            .fontWeight(FontWeight.Bold)
                            .color(Theme.Gold.rgb)
                            .styleModifier {
                                property("letter-spacing", "0.14em")
                                property("text-transform", "uppercase")
                            }
                            .toAttrs()
                    ) {
                        Text("Andres.Tyria")
                    }
                }
                LanguageTogglePill(lang = lang, onToggleLanguage = onToggleLanguage)
            }
            Section.entries.forEach { section ->
                Link(
                    modifier = NavigationItemStyle.toModifier()
                        .padding(topBottom = 12.px)
                        .margin(bottom = 6.px)
                        .fontFamily(FONT_DISPLAY)
                        .fontSize(18.px)
                        .fontWeight(FontWeight.Bold)
                        .color(Theme.Secondary.rgb)
                        .textDecorationLine(TextDecorationLine.None)
                        .onClick { closeMenu() },
                    path = section.path,
                    text = section.localizedTitle(lang),
                    openInternalLinksStrategy = OpenLinkStrategy.IN_PLACE
                )
            }
        }
    }
}
