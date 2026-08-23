package com.shmbles.web.sections

import androidx.compose.runtime.*
import com.shmbles.web.components.Header
import com.shmbles.web.components.SocialBar
import com.shmbles.web.models.Language
import com.shmbles.web.models.LocalLanguage
import com.shmbles.web.models.Section
import com.shmbles.web.models.Theme
import com.shmbles.web.styles.Gw2BrushButtonStyle
import com.shmbles.web.styles.Gw2FrameStyle
import com.shmbles.web.styles.Gw2SecondaryButtonStyle
import com.shmbles.web.styles.MainImageStyle
import com.shmbles.web.util.Constants
import com.shmbles.web.util.Constants.EMAIL
import com.shmbles.web.util.Constants.FONT_DISPLAY
import com.shmbles.web.util.Constants.FONT_FAMILY
import com.shmbles.web.util.Constants.LINKEDIN
import com.shmbles.web.util.Constants.SECTION_WIDTH
import com.shmbles.web.util.Res
import com.varabyte.kobweb.compose.css.Cursor
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.css.ObjectFit
import com.varabyte.kobweb.compose.foundation.layout.Arrangement
import com.varabyte.kobweb.compose.foundation.layout.Box
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.foundation.layout.Row
import com.varabyte.kobweb.compose.ui.Alignment
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.styleModifier
import com.varabyte.kobweb.compose.ui.toAttrs
import com.varabyte.kobweb.navigation.OpenLinkStrategy
import com.varabyte.kobweb.silk.components.graphics.Image
import com.varabyte.kobweb.silk.components.layout.SimpleGrid
import com.varabyte.kobweb.silk.components.layout.numColumns
import com.varabyte.kobweb.silk.components.navigation.Link
import com.varabyte.kobweb.silk.style.breakpoint.Breakpoint
import com.varabyte.kobweb.silk.style.breakpoint.displayIfAtLeast
import com.varabyte.kobweb.silk.style.toModifier
import com.varabyte.kobweb.silk.theme.breakpoint.rememberBreakpoint
import kotlinx.browser.window
import kotlinx.coroutines.delay
import org.jetbrains.compose.web.css.AlignItems
import org.jetbrains.compose.web.css.DisplayStyle
import org.jetbrains.compose.web.css.JustifyContent
import org.jetbrains.compose.web.css.percent
import org.jetbrains.compose.web.css.px
import org.jetbrains.compose.web.dom.H1
import org.jetbrains.compose.web.dom.H2
import org.jetbrains.compose.web.dom.P
import org.jetbrains.compose.web.dom.Span
import org.jetbrains.compose.web.dom.Text

@Composable
fun MainSection(
    onMenuClicked: () -> Unit,
    onToggleLanguage: () -> Unit = {},
    onOpenPalette: () -> Unit = {}
) {
    val breakpoint = rememberBreakpoint()
    Box(
        modifier = Modifier
            .id(Section.Home.id)
            .maxWidth(SECTION_WIDTH.px)
            .fillMaxWidth()
            .styleModifier {
                property(
                    "background",
                    "radial-gradient(ellipse at 12% 20%, rgba(184, 41, 47, 0.22) 0%, transparent 48%), " +
                        "radial-gradient(ellipse at 88% 25%, rgba(0, 167, 142, 0.20) 0%, transparent 48%), " +
                        "linear-gradient(180deg, #13161E 0%, #0F1115 100%)"
                )
                property("border-bottom", "1px solid rgba(200, 162, 88, 0.28)")
            },
        contentAlignment = Alignment.TopCenter
    ) {
        MainContent(
            breakpoint = breakpoint,
            onMenuClicked = onMenuClicked,
            onToggleLanguage = onToggleLanguage,
            onOpenPalette = onOpenPalette
        )
    }
}

@Composable
fun MainContent(
    breakpoint: Breakpoint,
    onMenuClicked: () -> Unit,
    onToggleLanguage: () -> Unit = {},
    onOpenPalette: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = if (breakpoint >= Breakpoint.MD) 64.px else 40.px),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        Header(
            onMenuClicked = onMenuClicked,
            onToggleLanguage = onToggleLanguage,
            onOpenPalette = onOpenPalette
        )
        SimpleGrid(
            modifier = Modifier
                .fillMaxWidth(if (breakpoint >= Breakpoint.MD) 84.percent else 92.percent)
                .maxWidth(1200.px)
                .margin(top = if (breakpoint >= Breakpoint.MD) 20.px else 8.px)
                .gap(if (breakpoint >= Breakpoint.MD) 40.px else 28.px),
            numColumns = numColumns(base = 1, md = 2)
        ) {
            MainText(breakpoint = breakpoint)
            HeroSheetPanel()
        }
    }
}

@Composable
fun MainText(breakpoint: Breakpoint) {
    val lang = LocalLanguage.current
    var emailCopied by remember { mutableStateOf(false) }

    LaunchedEffect(emailCopied) {
        if (emailCopied) {
            delay(2500)
            emailCopied = false
        }
    }

    fun copyEmail() {
        try {
            window.navigator.clipboard.writeText(EMAIL)
        } catch (_: Throwable) {
            // Clipboard unavailable in restricted contexts; still provide visual feedback
        }
        emailCopied = true
    }

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (breakpoint >= Breakpoint.MD) Arrangement.Start else Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(modifier = Modifier.displayIfAtLeast(Breakpoint.MD)) {
            SocialBar()
        }
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = if (breakpoint >= Breakpoint.MD) Alignment.Start else Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .margin(bottom = 16.px)
                    .padding(leftRight = 12.px, topBottom = 6.px)
                    .styleModifier {
                        property("background-color", "rgba(22, 25, 32, 0.9)")
                        property("border", "1px solid rgba(200, 162, 88, 0.42)")
                    }
            ) {
                Span(
                    attrs = Modifier
                        .fontFamily(FONT_FAMILY)
                        .fontSize(12.px)
                        .fontWeight(FontWeight.Medium)
                        .color(Theme.Gold.rgb)
                        .styleModifier {
                            property("letter-spacing", "0.10em")
                            property("text-transform", "uppercase")
                        }
                        .toAttrs()
                ) {
                    Text("⚔ ${Constants.professionBadge(lang)}")
                }
            }

            P(
                attrs = Modifier
                    .margin(top = 0.px, bottom = 4.px)
                    .fontFamily(FONT_FAMILY)
                    .fontSize(if (breakpoint >= Breakpoint.MD) 14.px else 13.px)
                    .fontWeight(FontWeight.SemiBold)
                    .color(Theme.PrimaryGlow.rgb)
                    .styleModifier {
                        property("letter-spacing", "0.18em")
                        property("text-transform", "uppercase")
                    }
                    .toAttrs()
            ) {
                Text(if (lang == Language.ES) "Hola, Comandante — Soy" else "Hello, Commander — I'm")
            }

            H1(
                attrs = Modifier
                    .margin(top = 0.px, bottom = 4.px)
                    .fontFamily(FONT_DISPLAY)
                    .fontSize(if (breakpoint >= Breakpoint.LG) 52.px else if (breakpoint >= Breakpoint.MD) 42.px else 34.px)
                    .fontWeight(FontWeight.Bold)
                    .color(Theme.Secondary.rgb)
                    .styleModifier {
                        property("letter-spacing", "0.04em")
                        property("line-height", "1.12")
                    }
                    .toAttrs()
            ) {
                Text("ANDRES DIAZ")
            }

            H2(
                attrs = Modifier
                    .margin(top = 0.px, bottom = 16.px)
                    .fontFamily(FONT_DISPLAY)
                    .fontSize(if (breakpoint >= Breakpoint.MD) 18.px else 16.px)
                    .fontWeight(FontWeight.SemiBold)
                    .color(Theme.Gold.rgb)
                    .styleModifier {
                        property("letter-spacing", "0.06em")
                    }
                    .toAttrs()
            ) {
                Text(Constants.heroRole(lang))
            }

            P(
                attrs = Modifier
                    .margin(top = 0.px, bottom = 22.px)
                    .maxWidth(520.px)
                    .fontFamily(FONT_FAMILY)
                    .fontSize(14.px)
                    .fontWeight(FontWeight.Normal)
                    .color(Theme.Muted.rgb)
                    .styleModifier {
                        property("line-height", "1.65")
                    }
                    .toAttrs()
            ) {
                Text(Constants.resume(lang))
            }

            // Primary & Secondary CTAs
            Row(
                modifier = Modifier
                    .margin(bottom = 12.px)
                    .gap(12.px)
                    .styleModifier {
                        property("flex-wrap", "wrap")
                    },
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = if (breakpoint >= Breakpoint.MD) Arrangement.Start else Arrangement.Center
            ) {
                Link(
                    modifier = Gw2BrushButtonStyle.toModifier()
                        .display(DisplayStyle.Flex)
                        .alignItems(AlignItems.Center)
                        .justifyContent(JustifyContent.Center)
                        .padding(leftRight = 22.px, topBottom = 11.px)
                        .fontFamily(FONT_FAMILY)
                        .fontSize(13.px)
                        .fontWeight(FontWeight.SemiBold)
                        .cursor(Cursor.Pointer),
                    text = if (lang == Language.ES) "Enviar Invitación (LinkedIn)" else "Send Guild Invite (LinkedIn)",
                    path = LINKEDIN,
                    openExternalLinksStrategy = OpenLinkStrategy.IN_NEW_TAB
                )
                Link(
                    modifier = Gw2SecondaryButtonStyle.toModifier()
                        .display(DisplayStyle.Flex)
                        .alignItems(AlignItems.Center)
                        .justifyContent(JustifyContent.Center)
                        .padding(leftRight = 18.px, topBottom = 11.px)
                        .fontFamily(FONT_FAMILY)
                        .fontSize(13.px)
                        .fontWeight(FontWeight.Medium)
                        .cursor(Cursor.Pointer),
                    text = if (lang == Language.ES) "Explorar Armería" else "Inspect Armory",
                    path = Section.Armory.path,
                    openExternalLinksStrategy = OpenLinkStrategy.IN_PLACE
                )
            }

            // Quick Contact: Copy Email + Download CV
            Row(
                modifier = Modifier
                    .margin(bottom = 24.px)
                    .gap(10.px)
                    .styleModifier {
                        property("flex-wrap", "wrap")
                    },
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = if (breakpoint >= Breakpoint.MD) Arrangement.Start else Arrangement.Center
            ) {
                Box(
                    modifier = Gw2SecondaryButtonStyle.toModifier()
                        .id("copy-email-button")
                        .padding(leftRight = 14.px, topBottom = 8.px)
                        .cursor(Cursor.Pointer)
                        .role("button")
                        .tabIndex(0)
                        .ariaLabel("Copy email address")
                        .onClick { copyEmail() }
                        .onKeyDown { event ->
                            if (event.key == "Enter" || event.key == " ") {
                                event.preventDefault()
                                copyEmail()
                            }
                        }
                ) {
                    Span(
                        attrs = Modifier
                            .fontFamily(FONT_FAMILY)
                            .fontSize(12.px)
                            .fontWeight(FontWeight.Medium)
                            .color(if (emailCopied) Theme.PrimaryGlow.rgb else Theme.GoldSoft.rgb)
                            .toAttrs()
                    ) {
                        Text(
                            when {
                                emailCopied && lang == Language.ES -> "✓ ¡Copiado! ($EMAIL)"
                                emailCopied -> "✓ Copied ($EMAIL)"
                                lang == Language.ES -> "✉ Copiar Email"
                                else -> "✉ Copy Email"
                            }
                        )
                    }
                }

                Link(
                    modifier = Gw2SecondaryButtonStyle.toModifier()
                        .display(DisplayStyle.Flex)
                        .alignItems(AlignItems.Center)
                        .justifyContent(JustifyContent.Center)
                        .padding(leftRight = 14.px, topBottom = 8.px)
                        .fontFamily(FONT_FAMILY)
                        .fontSize(12.px)
                        .fontWeight(FontWeight.Medium)
                        .cursor(Cursor.Pointer),
                    text = if (lang == Language.ES) "📜 Descargar CV (PDF)" else "📜 Download CV (PDF)",
                    path = Constants.cvPdf(lang),
                    openExternalLinksStrategy = OpenLinkStrategy.IN_NEW_TAB
                )
            }

            // Mastery XP Bar
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .maxWidth(420.px)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .margin(bottom = 6.px),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Span(
                        attrs = Modifier
                            .fontFamily(FONT_FAMILY)
                            .fontSize(12.px)
                            .color(Theme.Muted.rgb)
                            .toAttrs()
                    ) {
                        Text(
                            if (lang == Language.ES) "Maestría: Arquitectura Móvil y KMP"
                            else "Mastery Track: Mobile & Clean Architecture"
                        )
                    }
                    Span(
                        attrs = Modifier
                            .fontFamily("ui-monospace, SFMono-Regular, Menlo, monospace")
                            .fontSize(12.px)
                            .fontWeight(FontWeight.SemiBold)
                            .color(Theme.Gold.rgb)
                            .toAttrs()
                    ) {
                        Text("85% XP")
                    }
                }
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(9.px)
                        .backgroundColor(Theme.ObsidianTrack.rgb)
                        .padding(all = 1.px)
                        .styleModifier {
                            property("border", "1px solid rgba(200, 162, 88, 0.4)")
                        }
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(85.percent)
                            .fillMaxHeight()
                            .styleModifier {
                                property("background", "linear-gradient(90deg, #B8292F 0%, #C8A258 55%, #00A78E 100%)")
                            }
                    )
                }
            }
        }
    }
}

@Composable
fun HeroSheetPanel() {
    val lang = LocalLanguage.current

    Column(
        modifier = Gw2FrameStyle.toModifier()
            .fillMaxWidth()
            .maxWidth(420.px)
            .padding(all = 20.px)
            .styleModifier {
                property("justify-self", "center")
            },
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.px)
                .margin(bottom = 16.px)
                .styleModifier {
                    property("border-bottom", "1px solid rgba(200, 162, 88, 0.25)")
                },
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Span(
                attrs = Modifier
                    .fontFamily(FONT_DISPLAY)
                    .fontSize(12.px)
                    .fontWeight(FontWeight.Bold)
                    .color(Theme.Gold.rgb)
                    .styleModifier {
                        property("letter-spacing", "0.14em")
                        property("text-transform", "uppercase")
                    }
                    .toAttrs()
            ) {
                Text(if (lang == Language.ES) "Ficha de Héroe" else "Hero Sheet")
            }
            Span(
                attrs = Modifier
                    .fontFamily("ui-monospace, SFMono-Regular, Menlo, monospace")
                    .fontSize(12.px)
                    .color(Theme.PrimaryGlow.rgb)
                    .toAttrs()
            ) {
                Text("ID: SHMBLES")
            }
        }

        Box(
            modifier = Modifier
                .size(185.px)
                .margin(bottom = 12.px)
                .padding(all = 4.px)
                .styleModifier {
                    property("border", "1px solid rgba(200, 162, 88, 0.55)")
                    property("background", "radial-gradient(circle, rgba(0,167,142,0.18) 0%, rgba(15,17,21,0.95) 75%)")
                },
            contentAlignment = Alignment.Center
        ) {
            Image(
                modifier = MainImageStyle.toModifier()
                    .fillMaxSize()
                    .objectFit(ObjectFit.Cover),
                src = Res.Image.main,
                description = "Andres Diaz Portrait"
            )
        }

        Box(
            modifier = Modifier
                .margin(bottom = 16.px)
                .padding(leftRight = 10.px, topBottom = 4.px)
                .styleModifier {
                    property("background-color", "rgba(0, 167, 142, 0.16)")
                    property("border", "1px solid rgba(0, 167, 142, 0.55)")
                }
        ) {
            Span(
                attrs = Modifier
                    .fontFamily(FONT_FAMILY)
                    .fontSize(12.px)
                    .fontWeight(FontWeight.SemiBold)
                    .color(Theme.PrimaryGlow.rgb)
                    .toAttrs()
            ) {
                Text(Constants.guildRepBadge(lang))
            }
        }

        SimpleGrid(
            modifier = Modifier
                .fillMaxWidth()
                .gap(8.px),
            numColumns = numColumns(base = 2)
        ) {
            Constants.loadoutItems(lang).forEach { (slot, gear) ->
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .backgroundColor(Theme.Background.rgb)
                        .padding(all = 10.px)
                        .styleModifier {
                            property("border", "1px solid rgba(255, 255, 255, 0.08)")
                        }
                ) {
                    Span(
                        attrs = Modifier
                            .fontFamily(FONT_FAMILY)
                            .fontSize(11.px)
                            .color(Theme.Muted.rgb)
                            .margin(bottom = 2.px)
                            .toAttrs()
                    ) {
                        Text(slot)
                    }
                    Span(
                        attrs = Modifier
                            .fontFamily(FONT_FAMILY)
                            .fontSize(13.px)
                            .fontWeight(FontWeight.SemiBold)
                            .color(Theme.Secondary.rgb)
                            .toAttrs()
                    ) {
                        Text(gear)
                    }
                }
            }
        }
    }
}
