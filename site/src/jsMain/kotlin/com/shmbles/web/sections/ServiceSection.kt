package com.shmbles.web.sections

import androidx.compose.runtime.*
import com.shmbles.web.components.SectionTitle
import com.shmbles.web.models.Language
import com.shmbles.web.models.LocalLanguage
import com.shmbles.web.models.Section
import com.shmbles.web.models.Service
import com.shmbles.web.models.Theme
import com.shmbles.web.styles.Gw2FrameStyle
import com.shmbles.web.styles.Gw2TraitNodeStyle
import com.shmbles.web.util.Constants.FONT_DISPLAY
import com.shmbles.web.util.Constants.FONT_FAMILY
import com.shmbles.web.util.Constants.SECTION_WIDTH
import com.shmbles.web.util.ObserveViewportEntered
import com.shmbles.web.util.scrollReveal
import com.varabyte.kobweb.compose.css.Cursor
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.foundation.layout.Arrangement
import com.varabyte.kobweb.compose.foundation.layout.Box
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.foundation.layout.Row
import com.varabyte.kobweb.compose.ui.Alignment
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.styleModifier
import com.varabyte.kobweb.compose.ui.toAttrs
import com.varabyte.kobweb.silk.components.graphics.Image
import com.varabyte.kobweb.silk.components.layout.SimpleGrid
import com.varabyte.kobweb.silk.components.layout.numColumns
import com.varabyte.kobweb.silk.style.breakpoint.Breakpoint
import com.varabyte.kobweb.silk.style.breakpoint.displayIfAtLeast
import com.varabyte.kobweb.silk.style.toModifier
import com.varabyte.kobweb.silk.theme.breakpoint.rememberBreakpoint
import org.jetbrains.compose.web.css.LineStyle
import org.jetbrains.compose.web.css.percent
import org.jetbrains.compose.web.css.px
import org.jetbrains.compose.web.dom.H3
import org.jetbrains.compose.web.dom.P
import org.jetbrains.compose.web.dom.Span
import org.jetbrains.compose.web.dom.Text

@Composable
fun ServiceSection() {
    val breakpoint = rememberBreakpoint()
    var visible by remember { mutableStateOf(false) }

    ObserveViewportEntered(
        sectionId = Section.Service.id,
        onViewportEntered = { visible = true }
    )

    Box(
        modifier = Modifier
            .id(Section.Service.id)
            .maxWidth(SECTION_WIDTH.px)
            .fillMaxWidth()
            .padding(bottom = if (breakpoint >= Breakpoint.MD) 84.px else 48.px)
            .scrollReveal(visible),
        contentAlignment = Alignment.Center
    ) {
        ServiceContent(breakpoint)
    }
}

@Composable
fun ServiceContent(breakpoint: Breakpoint) {
    val lang = LocalLanguage.current
    var selectedService by remember { mutableStateOf(Service.Android) }

    Column(
        modifier = Gw2FrameStyle.toModifier()
            .fillMaxWidth(if (breakpoint >= Breakpoint.MD) 84.percent else 92.percent)
            .maxWidth(1200.px)
            .padding(all = if (breakpoint >= Breakpoint.MD) 28.px else 20.px)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .margin(bottom = 24.px)
                .gap(12.px)
                .styleModifier {
                    property("flex-wrap", "wrap")
                },
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Bottom
        ) {
            SectionTitle(section = Section.Service)
            Box(
                modifier = Modifier
                    .backgroundColor(Theme.Background.rgb)
                    .padding(leftRight = 12.px, topBottom = 6.px)
                    .styleModifier {
                        property("border", "1px solid rgba(200, 162, 88, 0.4)")
                    }
            ) {
                Span(
                    attrs = Modifier
                        .fontFamily(FONT_FAMILY)
                        .fontSize(12.px)
                        .color(Theme.Gold.rgb)
                        .toAttrs()
                ) {
                    Text(
                        if (lang == Language.ES) "6 / 6 Gran Maestro · Toca un nodo"
                        else "6 / 6 Grandmaster Unlocked · Click a node"
                    )
                }
            }
        }

        SimpleGrid(
            modifier = Modifier
                .fillMaxWidth()
                .gap(24.px),
            numColumns = numColumns(base = 1, lg = 2)
        ) {
            TraitNodeLine(
                selectedService = selectedService,
                lang = lang,
                onSelect = { selectedService = it }
            )
            TraitDetailTooltip(service = selectedService, lang = lang)
        }
    }
}

@Composable
private fun TraitNodeLine(
    selectedService: Service,
    lang: Language,
    onSelect: (Service) -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(topBottom = 16.px),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .displayIfAtLeast(Breakpoint.SM)
                .fillMaxWidth(84.percent)
                .height(2.px)
                .margin(bottom = 24.px)
                .styleModifier {
                    property("background", "linear-gradient(90deg, rgba(200,162,88,0.25) 0%, rgba(200,162,88,0.85) 55%, rgba(0,167,142,0.85) 100%)")
                }
        )

        SimpleGrid(
            modifier = Modifier
                .fillMaxWidth()
                .gap(16.px)
                .styleModifier {
                    property("z-index", "1")
                },
            numColumns = numColumns(base = 3, sm = 6)
        ) {
            Service.entries.forEach { service ->
                val isSelected = service == selectedService
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .cursor(Cursor.Pointer)
                        .role("button")
                        .tabIndex(0)
                        .ariaLabel("Select ${service.localizedTitle(lang)}")
                        .onClick { onSelect(service) }
                        .onKeyDown { event ->
                            if (event.key == "Enter" || event.key == " ") {
                                event.preventDefault()
                                onSelect(service)
                            }
                        },
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Gw2TraitNodeStyle.toModifier()
                            .margin(bottom = 12.px)
                            .styleModifier {
                                if (isSelected) {
                                    property("background", "linear-gradient(135deg, #C8A258 0%, #00A78E 100%)")
                                    property("border", "2px solid #FFF0C2")
                                    property("box-shadow", "0 0 18px rgba(200, 162, 88, 0.65)")
                                    property("transform", "rotate(45deg) scale(1.10)")
                                }
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Span(
                            attrs = Modifier
                                .fontFamily(FONT_DISPLAY)
                                .fontSize(13.px)
                                .fontWeight(FontWeight.Bold)
                                .color(if (isSelected) Theme.Background.rgb else Theme.Gold.rgb)
                                .styleModifier {
                                    property("transform", "rotate(-45deg)")
                                }
                                .toAttrs()
                        ) {
                            Text("${service.ordinal + 1}")
                        }
                    }

                    Span(
                        attrs = Modifier
                            .fontFamily(FONT_FAMILY)
                            .fontSize(12.px)
                            .fontWeight(if (isSelected) FontWeight.SemiBold else FontWeight.Normal)
                            .color(if (isSelected) Theme.GoldSoft.rgb else Theme.Muted.rgb)
                            .styleModifier {
                                property("text-align", "center")
                            }
                            .toAttrs()
                    ) {
                        Text(service.localizedShortTitle(lang))
                    }
                }
            }
        }
    }
}

@Composable
private fun TraitDetailTooltip(service: Service, lang: Language) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .backgroundColor(Theme.ObsidianTrack.rgb)
            .padding(all = 20.px)
            .styleModifier {
                property("border", "1px solid rgba(200, 162, 88, 0.5)")
            },
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.px)
                .margin(bottom = 12.px)
                .gap(12.px)
                .styleModifier {
                    property("border-bottom", "1px solid rgba(200, 162, 88, 0.25)")
                    property("flex-wrap", "wrap")
                },
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.gap(12.px)) {
                Box(
                    modifier = Modifier
                        .classNames("service-icon-box")
                        .padding(all = 8.px)
                        .backgroundColor(Theme.Surface.rgb)
                        .border(width = 1.px, style = LineStyle.Solid, color = Theme.Gold.rgb)
                ) {
                    Image(
                        modifier = Modifier
                            .size(26.px)
                            .styleModifier {
                                property("filter", "brightness(0) invert(88%) sepia(24%) saturate(600%) hue-rotate(5deg)")
                            },
                        src = service.icon,
                        alt = service.imageDesc
                    )
                }
                H3(
                    attrs = Modifier
                        .margin(topBottom = 0.px)
                        .fontFamily(FONT_DISPLAY)
                        .fontSize(18.px)
                        .fontWeight(FontWeight.Bold)
                        .color(Theme.Gold.rgb)
                        .toAttrs()
                ) {
                    Text(service.localizedTitle(lang))
                }
            }

            Box(
                modifier = Modifier
                    .padding(leftRight = 10.px, topBottom = 4.px)
                    .styleModifier {
                        property("background-color", "rgba(0, 167, 142, 0.15)")
                        property("border", "1px solid rgba(0, 167, 142, 0.45)")
                    }
            ) {
                Span(
                    attrs = Modifier
                        .fontFamily(FONT_FAMILY)
                        .fontSize(12.px)
                        .color(Theme.PrimaryGlow.rgb)
                        .toAttrs()
                ) {
                    Text(service.localizedTier(lang))
                }
            }
        }

        P(
            attrs = Modifier
                .margin(top = 0.px, bottom = 12.px)
                .fontFamily(FONT_FAMILY)
                .fontSize(14.px)
                .color(Theme.Secondary.rgb)
                .styleModifier {
                    property("line-height", "1.65")
                }
                .toAttrs()
        ) {
            Text(service.localizedDescription(lang))
        }

        P(
            attrs = Modifier
                .margin(topBottom = 0.px)
                .fontFamily("ui-monospace, SFMono-Regular, Menlo, monospace")
                .fontSize(12.px)
                .color(Theme.PrimaryGlow.rgb)
                .toAttrs()
        ) {
            val prefix = if (lang == Language.ES) "✦ Efecto:" else "✦ Trait Effect:"
            Text("$prefix ${service.localizedTraitBonus(lang)}")
        }
    }
}
