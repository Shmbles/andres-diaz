package com.shmbles.web.components

import androidx.compose.runtime.Composable
import com.shmbles.web.models.Language
import com.shmbles.web.models.LocalLanguage
import com.shmbles.web.models.Section
import com.shmbles.web.models.Theme
import com.shmbles.web.styles.LogoStyle
import com.shmbles.web.styles.NavigationItemStyle
import com.shmbles.web.util.Constants.FONT_DISPLAY
import com.shmbles.web.util.Constants.FONT_FAMILY
import com.varabyte.kobweb.compose.css.Cursor
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.css.TextDecorationLine
import com.varabyte.kobweb.compose.foundation.layout.Arrangement
import com.varabyte.kobweb.compose.foundation.layout.Box
import com.varabyte.kobweb.compose.foundation.layout.Row
import com.varabyte.kobweb.compose.ui.Alignment
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.styleModifier
import com.varabyte.kobweb.compose.ui.toAttrs
import com.varabyte.kobweb.silk.components.icons.fa.FaBars
import com.varabyte.kobweb.silk.components.icons.fa.IconSize
import com.varabyte.kobweb.silk.components.navigation.Link
import com.varabyte.kobweb.silk.style.breakpoint.Breakpoint
import com.varabyte.kobweb.silk.style.breakpoint.displayIfAtLeast
import com.varabyte.kobweb.silk.style.breakpoint.displayUntil
import com.varabyte.kobweb.silk.style.toModifier
import com.varabyte.kobweb.silk.theme.breakpoint.rememberBreakpoint
import org.jetbrains.compose.web.css.LineStyle
import org.jetbrains.compose.web.css.percent
import org.jetbrains.compose.web.css.px
import org.jetbrains.compose.web.dom.Span
import org.jetbrains.compose.web.dom.Text

@Composable
fun Header(
    onMenuClicked: () -> Unit,
    onToggleLanguage: () -> Unit = {},
    onOpenPalette: () -> Unit = {}
) {
    val breakpoint = rememberBreakpoint()
    val lang = LocalLanguage.current

    Row(
        modifier = Modifier
            .fillMaxWidth(if (breakpoint > Breakpoint.MD) 84.percent else 92.percent)
            .maxWidth(1200.px)
            .margin(topBottom = if (breakpoint > Breakpoint.MD) 28.px else 18.px),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        LeftSide(onMenuClicked = onMenuClicked)
        RightSide(lang = lang)
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.gap(10.px)
        ) {
            Box(
                modifier = Modifier
                    .id("waypoint-button")
                    .displayIfAtLeast(Breakpoint.MD)
                    .padding(leftRight = 10.px, topBottom = 6.px)
                    .backgroundColor(Theme.Surface.rgb)
                    .cursor(Cursor.Pointer)
                    .role("button")
                    .tabIndex(0)
                    .ariaLabel("Open fast travel command palette")
                    .styleModifier {
                        property("border", "1px solid rgba(200, 162, 88, 0.45)")
                    }
                    .onClick { onOpenPalette() }
                    .onKeyDown { event ->
                        if (event.key == "Enter" || event.key == " ") {
                            event.preventDefault()
                            onOpenPalette()
                        }
                    }
            ) {
                Span(
                    attrs = Modifier
                        .fontFamily("ui-monospace, SFMono-Regular, Menlo, monospace")
                        .fontSize(12.px)
                        .fontWeight(FontWeight.SemiBold)
                        .color(Theme.GoldSoft.rgb)
                        .toAttrs()
                ) {
                    Text("⌘K")
                }
            }
            LanguageTogglePill(lang = lang, onToggleLanguage = onToggleLanguage)
            Box(
                modifier = Modifier
                    .displayIfAtLeast(Breakpoint.LG)
                    .padding(leftRight = 12.px, topBottom = 6.px)
                    .borderRadius(r = 4.px)
                    .styleModifier {
                        property("background-color", "rgba(0, 167, 142, 0.12)")
                        property("border", "1px solid rgba(0, 167, 142, 0.45)")
                    }
            ) {
                Span(
                    attrs = Modifier
                        .fontFamily(FONT_FAMILY)
                        .fontSize(12.px)
                        .fontWeight(FontWeight.Medium)
                        .color(Theme.PrimaryGlow.rgb)
                        .toAttrs()
                ) {
                    Text(
                        if (lang == Language.ES) "● LFG · Abierto a Retos"
                        else "● LFG · Open to Quests"
                    )
                }
            }
        }
    }
}

@Composable
fun LanguageTogglePill(lang: Language, onToggleLanguage: () -> Unit) {
    Row(
        modifier = Modifier
            .id("lang-toggle")
            .padding(leftRight = 10.px, topBottom = 6.px)
            .gap(6.px)
            .backgroundColor(Theme.Surface.rgb)
            .cursor(Cursor.Pointer)
            .role("button")
            .tabIndex(0)
            .ariaLabel("Switch language")
            .styleModifier {
                property("border", "1px solid rgba(200, 162, 88, 0.45)")
            }
            .onClick { onToggleLanguage() }
            .onKeyDown { event ->
                if (event.key == "Enter" || event.key == " ") {
                    event.preventDefault()
                    onToggleLanguage()
                }
            },
        verticalAlignment = Alignment.CenterVertically
    ) {
        Span(
            attrs = Modifier
                .fontFamily("ui-monospace, SFMono-Regular, Menlo, monospace")
                .fontSize(12.px)
                .fontWeight(if (lang == Language.EN) FontWeight.Bold else FontWeight.Normal)
                .color(if (lang == Language.EN) Theme.Gold.rgb else Theme.Muted.rgb)
                .toAttrs()
        ) {
            Text("EN")
        }
        Span(
            attrs = Modifier
                .fontSize(12.px)
                .color(Theme.Muted.rgb)
                .toAttrs()
        ) {
            Text("|")
        }
        Span(
            attrs = Modifier
                .fontFamily("ui-monospace, SFMono-Regular, Menlo, monospace")
                .fontSize(12.px)
                .fontWeight(if (lang == Language.ES) FontWeight.Bold else FontWeight.Normal)
                .color(if (lang == Language.ES) Theme.Gold.rgb else Theme.Muted.rgb)
                .toAttrs()
        ) {
            Text("ES")
        }
    }
}

@Composable
fun LeftSide(onMenuClicked: () -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.gap(12.px)) {
        FaBars(
            modifier = Modifier
                .id("mobile-menu-button")
                .displayUntil(Breakpoint.MD)
                .color(Theme.Gold.rgb)
                .cursor(Cursor.Pointer)
                .ariaLabel("Open navigation menu")
                .role("button")
                .tabIndex(0)
                .onClick { onMenuClicked() }
                .onKeyDown { event ->
                    if (event.key == "Enter" || event.key == " ") {
                        event.preventDefault()
                        onMenuClicked()
                    }
                },
            size = IconSize.XL
        )
        Link(
            modifier = Modifier.textDecorationLine(TextDecorationLine.None),
            path = Section.Home.path
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.gap(12.px)) {
                Box(
                    modifier = LogoStyle.toModifier()
                        .size(32.px)
                        .backgroundColor(Theme.SurfaceElevated.rgb)
                        .border(width = 2.px, style = LineStyle.Solid, color = Theme.Gold.rgb)
                        .styleModifier {
                            property("transform", "rotate(45deg)")
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Span(
                        attrs = Modifier
                            .fontFamily(FONT_DISPLAY)
                            .fontSize(14.px)
                            .fontWeight(FontWeight.Bold)
                            .color(Theme.Gold.rgb)
                            .styleModifier {
                                property("transform", "rotate(-45deg)")
                            }
                            .toAttrs()
                    ) {
                        Text("A")
                    }
                }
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
        }
    }
}

@Composable
fun RightSide(lang: Language) {
    Row(
        modifier = Modifier
            .displayIfAtLeast(Breakpoint.MD)
            .padding(leftRight = 22.px, topBottom = 10.px)
            .gap(22.px)
            .styleModifier {
                property("background-color", "rgba(22, 25, 32, 0.92)")
                property("border", "1px solid rgba(200, 162, 88, 0.35)")
            },
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Section.entries.forEach { section ->
            Link(
                modifier = NavigationItemStyle.toModifier()
                    .fontFamily(FONT_FAMILY)
                    .fontSize(13.px)
                    .fontWeight(FontWeight.SemiBold)
                    .textDecorationLine(TextDecorationLine.None)
                    .styleModifier {
                        property("letter-spacing", "0.10em")
                        property("text-transform", "uppercase")
                    },
                path = section.path,
                text = section.localizedTitle(lang)
            )
        }
    }
}
