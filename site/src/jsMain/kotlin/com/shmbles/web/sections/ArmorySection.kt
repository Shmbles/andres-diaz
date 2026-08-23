package com.shmbles.web.sections

import androidx.compose.runtime.*
import com.shmbles.web.components.SectionTitle
import com.shmbles.web.models.Language
import com.shmbles.web.models.LocalLanguage
import com.shmbles.web.models.Project
import com.shmbles.web.models.Section
import com.shmbles.web.models.Theme
import com.shmbles.web.styles.Gw2FrameStyle
import com.shmbles.web.styles.Gw2SecondaryButtonStyle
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
import com.varabyte.kobweb.navigation.OpenLinkStrategy
import com.varabyte.kobweb.silk.components.layout.SimpleGrid
import com.varabyte.kobweb.silk.components.layout.numColumns
import com.varabyte.kobweb.silk.components.navigation.Link
import com.varabyte.kobweb.silk.style.breakpoint.Breakpoint
import com.varabyte.kobweb.silk.style.toModifier
import com.varabyte.kobweb.silk.theme.breakpoint.rememberBreakpoint
import org.jetbrains.compose.web.css.AlignItems
import org.jetbrains.compose.web.css.DisplayStyle
import org.jetbrains.compose.web.css.JustifyContent
import org.jetbrains.compose.web.css.percent
import org.jetbrains.compose.web.css.px
import org.jetbrains.compose.web.dom.H3
import org.jetbrains.compose.web.dom.P
import org.jetbrains.compose.web.dom.Span
import org.jetbrains.compose.web.dom.Text

@Composable
fun ArmorySection() {
    val breakpoint = rememberBreakpoint()
    var visible by remember { mutableStateOf(false) }

    ObserveViewportEntered(
        sectionId = Section.Armory.id,
        onViewportEntered = { visible = true }
    )

    Box(
        modifier = Modifier
            .id(Section.Armory.id)
            .maxWidth(SECTION_WIDTH.px)
            .fillMaxWidth()
            .padding(bottom = if (breakpoint >= Breakpoint.MD) 84.px else 48.px)
            .scrollReveal(visible),
        contentAlignment = Alignment.Center
    ) {
        ArmoryContent(breakpoint)
    }
}

@Composable
private fun ArmoryContent(breakpoint: Breakpoint) {
    val lang = LocalLanguage.current

    Column(
        modifier = Modifier
            .fillMaxWidth(if (breakpoint >= Breakpoint.MD) 84.percent else 92.percent)
            .maxWidth(1200.px),
        horizontalAlignment = Alignment.Start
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
            SectionTitle(section = Section.Armory)
            Span(
                attrs = Modifier
                    .fontFamily(FONT_FAMILY)
                    .fontSize(12.px)
                    .color(Theme.Muted.rgb)
                    .toAttrs()
            ) {
                Text(
                    if (lang == Language.ES) "Proyectos destacados en GitHub"
                    else "Open-source quests on GitHub"
                )
            }
        }

        SimpleGrid(
            modifier = Modifier
                .fillMaxWidth()
                .gap(20.px),
            numColumns = numColumns(base = 1, md = 3)
        ) {
            Project.entries.forEach { project ->
                ProjectQuestCard(project = project, lang = lang)
            }
        }
    }
}

@Composable
private fun ProjectQuestCard(project: Project, lang: Language) {
    Column(
        modifier = Gw2FrameStyle.toModifier()
            .fillMaxWidth()
            .padding(all = 22.px)
            .styleModifier {
                property("border-top", "2px solid ${project.rarity.borderHex}")
            },
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Box(
                modifier = Modifier
                    .margin(bottom = 14.px)
                    .padding(leftRight = 10.px, topBottom = 4.px)
                    .styleModifier {
                        property("background-color", project.rarity.badgeBg)
                        property("border", "1px solid ${project.rarity.borderHex}")
                    }
            ) {
                Span(
                    attrs = Modifier
                        .fontFamily(FONT_FAMILY)
                        .fontSize(11.px)
                        .fontWeight(FontWeight.SemiBold)
                        .styleModifier {
                            property("color", project.rarity.badgeTextHex)
                            property("letter-spacing", "0.08em")
                            property("text-transform", "uppercase")
                        }
                        .toAttrs()
                ) {
                    Text(project.localizedRarity(lang))
                }
            }

            H3(
                attrs = Modifier
                    .margin(top = 0.px, bottom = 10.px)
                    .fontFamily(FONT_DISPLAY)
                    .fontSize(20.px)
                    .fontWeight(FontWeight.Bold)
                    .color(Theme.Secondary.rgb)
                    .toAttrs()
            ) {
                Text(project.title)
            }

            P(
                attrs = Modifier
                    .margin(top = 0.px, bottom = 16.px)
                    .fontFamily(FONT_FAMILY)
                    .fontSize(14.px)
                    .color(Theme.Muted.rgb)
                    .styleModifier {
                        property("line-height", "1.65")
                    }
                    .toAttrs()
            ) {
                Text(project.localizedDescription(lang))
            }
        }

        Column(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .margin(bottom = 16.px)
                    .gap(6.px)
                    .styleModifier {
                        property("flex-wrap", "wrap")
                    }
            ) {
                project.tags.forEach { tag ->
                    Box(
                        modifier = Modifier
                            .backgroundColor(Theme.ObsidianTrack.rgb)
                            .padding(leftRight = 8.px, topBottom = 4.px)
                            .styleModifier {
                                property("border", "1px solid rgba(255, 255, 255, 0.10)")
                            }
                    ) {
                        Span(
                            attrs = Modifier
                                .fontFamily("ui-monospace, SFMono-Regular, Menlo, monospace")
                                .fontSize(11.px)
                                .color(Theme.GoldSoft.rgb)
                                .toAttrs()
                        ) {
                            Text(tag)
                        }
                    }
                }
            }

            Link(
                modifier = Gw2SecondaryButtonStyle.toModifier()
                    .fillMaxWidth()
                    .display(DisplayStyle.Flex)
                    .alignItems(AlignItems.Center)
                    .justifyContent(JustifyContent.Center)
                    .padding(topBottom = 9.px, leftRight = 14.px)
                    .fontFamily(FONT_FAMILY)
                    .fontSize(13.px)
                    .fontWeight(FontWeight.SemiBold)
                    .cursor(Cursor.Pointer),
                text = if (lang == Language.ES) "Ver Repositorio →" else "Inspect Repository →",
                path = project.url,
                openExternalLinksStrategy = OpenLinkStrategy.IN_NEW_TAB
            )
        }
    }
}
