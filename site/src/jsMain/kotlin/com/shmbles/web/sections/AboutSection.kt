package com.shmbles.web.sections

import androidx.compose.runtime.*
import com.shmbles.web.components.SectionTitle
import com.shmbles.web.components.SkillBar
import com.shmbles.web.models.ImpactMetric
import com.shmbles.web.models.Language
import com.shmbles.web.models.LocalLanguage
import com.shmbles.web.models.Section
import com.shmbles.web.models.Skill
import com.shmbles.web.models.Theme
import com.shmbles.web.styles.AboutImageStyle
import com.shmbles.web.styles.AboutTextStyle
import com.shmbles.web.styles.Gw2FrameStyle
import com.shmbles.web.util.Constants
import com.shmbles.web.util.Constants.FONT_DISPLAY
import com.shmbles.web.util.Constants.FONT_FAMILY
import com.shmbles.web.util.Constants.SECTION_WIDTH
import com.shmbles.web.util.ObserveViewportEntered
import com.shmbles.web.util.Res
import com.shmbles.web.util.scrollReveal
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
import com.varabyte.kobweb.silk.components.graphics.Image
import com.varabyte.kobweb.silk.components.layout.SimpleGrid
import com.varabyte.kobweb.silk.components.layout.numColumns
import com.varabyte.kobweb.silk.style.breakpoint.Breakpoint
import com.varabyte.kobweb.silk.style.toModifier
import com.varabyte.kobweb.silk.theme.breakpoint.rememberBreakpoint
import org.jetbrains.compose.web.css.percent
import org.jetbrains.compose.web.css.px
import org.jetbrains.compose.web.dom.H3
import org.jetbrains.compose.web.dom.P
import org.jetbrains.compose.web.dom.Span
import org.jetbrains.compose.web.dom.Text

@Composable
fun AboutSection() {
    val breakpoint = rememberBreakpoint()
    var viewportEntered by remember { mutableStateOf(false) }

    ObserveViewportEntered(
        sectionId = Section.About.id,
        distanceFromTop = 700.0,
        onViewportEntered = {
            viewportEntered = true
        }
    )

    Box(
        modifier = Modifier
            .id(Section.About.id)
            .maxWidth(SECTION_WIDTH.px)
            .fillMaxWidth()
            .padding(topBottom = if (breakpoint >= Breakpoint.MD) 84.px else 48.px)
            .scrollReveal(viewportEntered),
        contentAlignment = Alignment.Center
    ) {
        AboutContent(breakpoint, viewportEntered)
    }
}

@Composable
fun AboutContent(breakpoint: Breakpoint, viewportEntered: Boolean) {
    Column(
        modifier = Modifier
            .fillMaxWidth(if (breakpoint >= Breakpoint.MD) 84.percent else 92.percent)
            .maxWidth(1200.px)
            .gap(24.px)
    ) {
        ImpactMetricsStrip()
        SimpleGrid(
            modifier = Modifier
                .fillMaxWidth()
                .gap(24.px),
            numColumns = numColumns(base = 1, md = 2)
        ) {
            CommanderDossierCard(breakpoint)
            CoreAttributesCard(viewportEntered = viewportEntered)
        }
    }
}

@Composable
private fun ImpactMetricsStrip() {
    val lang = LocalLanguage.current

    SimpleGrid(
        modifier = Modifier
            .fillMaxWidth()
            .gap(14.px),
        numColumns = numColumns(base = 2, md = 4)
    ) {
        ImpactMetric.entries.forEach { metric ->
            Column(
                modifier = Gw2FrameStyle.toModifier()
                    .fillMaxWidth()
                    .padding(all = 18.px),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Span(
                    attrs = Modifier
                        .fontFamily(FONT_DISPLAY)
                        .fontSize(26.px)
                        .fontWeight(FontWeight.Bold)
                        .color(Theme.PrimaryGlow.rgb)
                        .margin(bottom = 4.px)
                        .toAttrs()
                ) {
                    Text(metric.value)
                }
                P(
                    attrs = Modifier
                        .margin(top = 0.px, bottom = 4.px)
                        .fontFamily(FONT_FAMILY)
                        .fontSize(13.px)
                        .fontWeight(FontWeight.SemiBold)
                        .color(Theme.Gold.rgb)
                        .toAttrs()
                ) {
                    Text(metric.localizedLabel(lang))
                }
                P(
                    attrs = Modifier
                        .margin(topBottom = 0.px)
                        .fontFamily(FONT_FAMILY)
                        .fontSize(12.px)
                        .color(Theme.Muted.rgb)
                        .toAttrs()
                ) {
                    Text(metric.localizedDetail(lang))
                }
            }
        }
    }
}

@Composable
private fun CommanderDossierCard(breakpoint: Breakpoint) {
    val lang = LocalLanguage.current

    Column(
        modifier = Gw2FrameStyle.toModifier()
            .fillMaxWidth()
            .padding(all = 24.px),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .margin(bottom = 16.px)
                    .gap(16.px),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (breakpoint >= Breakpoint.SM) {
                    Box(
                        modifier = Modifier
                            .size(76.px)
                            .padding(all = 6.px)
                            .backgroundColor(Theme.ObsidianTrack.rgb)
                            .styleModifier {
                                property("border", "1px solid rgba(200, 162, 88, 0.5)")
                                property("flex-shrink", "0")
                            }
                    ) {
                        Image(
                            modifier = AboutImageStyle.toModifier()
                                .fillMaxSize()
                                .objectFit(ObjectFit.Contain),
                            src = Res.Image.about,
                            alt = "Andres Diaz Commander Crest"
                        )
                    }
                }
                SectionTitle(
                    modifier = Modifier.fillMaxWidth(),
                    section = Section.About
                )
            }

            P(
                attrs = AboutTextStyle.toModifier()
                    .margin(top = 8.px, bottom = 20.px)
                    .fontFamily(FONT_FAMILY)
                    .fontSize(15.px)
                    .fontWeight(FontWeight.Normal)
                    .color(Theme.Secondary.rgb)
                    .styleModifier {
                        property("line-height", "1.68")
                    }
                    .toAttrs()
            ) {
                Text(Constants.whyMe(lang))
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.px)
                .gap(8.px)
                .styleModifier {
                    property("border-top", "1px solid rgba(200, 162, 88, 0.20)")
                    property("flex-wrap", "wrap")
                }
        ) {
            Constants.commanderChips(lang).forEach { chip ->
                Box(
                    modifier = Modifier
                        .backgroundColor(Theme.Background.rgb)
                        .padding(leftRight = 10.px, topBottom = 5.px)
                        .styleModifier {
                            property("border", "1px solid rgba(200, 162, 88, 0.35)")
                        }
                ) {
                    Span(
                        attrs = Modifier
                            .fontFamily(FONT_FAMILY)
                            .fontSize(12.px)
                            .color(Theme.GoldSoft.rgb)
                            .toAttrs()
                    ) {
                        Text(chip)
                    }
                }
            }
        }
    }
}

@Composable
private fun CoreAttributesCard(viewportEntered: Boolean) {
    val lang = LocalLanguage.current

    Column(
        modifier = Gw2FrameStyle.toModifier()
            .fillMaxWidth()
            .padding(all = 24.px),
        verticalArrangement = Arrangement.Center
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .margin(bottom = 18.px),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Bottom
        ) {
            Column {
                P(
                    attrs = Modifier
                        .margin(top = 0.px, bottom = 4.px)
                        .fontFamily(FONT_FAMILY)
                        .fontSize(12.px)
                        .fontWeight(FontWeight.SemiBold)
                        .color(Theme.PrimaryGlow.rgb)
                        .styleModifier {
                            property("letter-spacing", "0.20em")
                            property("text-transform", "uppercase")
                        }
                        .toAttrs()
                ) {
                    Text(if (lang == Language.ES) "Panel de Héroe" else "Hero Panel")
                }
                H3(
                    attrs = Modifier
                        .margin(topBottom = 0.px)
                        .fontFamily(FONT_DISPLAY)
                        .fontSize(26.px)
                        .fontWeight(FontWeight.Bold)
                        .color(Theme.Gold.rgb)
                        .toAttrs()
                ) {
                    Text(if (lang == Language.ES) "Atributos Base" else "Core Attributes")
                }
            }
            Span(
                attrs = Modifier
                    .fontFamily(FONT_FAMILY)
                    .fontSize(12.px)
                    .color(Theme.Muted.rgb)
                    .toAttrs()
            ) {
                Text(if (lang == Language.ES) "Build Principal" else "Power Build")
            }
        }

        Skill.entries.forEach { skill ->
            SkillBar(
                title = skill.localizedTitle(lang),
                index = skill.ordinal,
                percentage = skill.percentage,
                animated = viewportEntered
            )
        }
    }
}
