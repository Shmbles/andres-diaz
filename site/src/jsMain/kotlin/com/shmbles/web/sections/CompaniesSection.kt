package com.shmbles.web.sections

import androidx.compose.runtime.*
import com.shmbles.web.components.CompanyCard
import com.shmbles.web.components.SectionTitle
import com.shmbles.web.models.Company
import com.shmbles.web.models.Language
import com.shmbles.web.models.LocalLanguage
import com.shmbles.web.models.Section
import com.shmbles.web.models.Theme
import com.shmbles.web.styles.Gw2FrameStyle
import com.shmbles.web.util.Constants.FONT_DISPLAY
import com.shmbles.web.util.Constants.FONT_FAMILY
import com.shmbles.web.util.Constants.SECTION_WIDTH
import com.shmbles.web.util.ObserveViewportEntered
import com.shmbles.web.util.scrollReveal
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
import com.varabyte.kobweb.silk.components.layout.SimpleGrid
import com.varabyte.kobweb.silk.components.layout.numColumns
import com.varabyte.kobweb.silk.style.breakpoint.Breakpoint
import com.varabyte.kobweb.silk.style.toModifier
import com.varabyte.kobweb.silk.theme.breakpoint.rememberBreakpoint
import org.jetbrains.compose.web.css.percent
import org.jetbrains.compose.web.css.px
import org.jetbrains.compose.web.dom.P
import org.jetbrains.compose.web.dom.Span
import org.jetbrains.compose.web.dom.Text

@Composable
fun CompaniesSection() {
    val breakpoint = rememberBreakpoint()
    var visible by remember { mutableStateOf(false) }

    ObserveViewportEntered(
        sectionId = Section.Companies.id,
        onViewportEntered = { visible = true }
    )

    Box(
        modifier = Modifier
            .id(Section.Companies.id)
            .maxWidth(SECTION_WIDTH.px)
            .fillMaxWidth()
            .padding(bottom = if (breakpoint >= Breakpoint.MD) 96.px else 56.px)
            .scrollReveal(visible),
        contentAlignment = Alignment.Center
    ) {
        CompaniesContent(breakpoint)
    }
}

@Composable
fun CompaniesContent(breakpoint: Breakpoint) {
    val lang = LocalLanguage.current
    var selectedCompany by remember { mutableStateOf(Company.MercadoLibre) }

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
            SectionTitle(section = Section.Companies)
            Span(
                attrs = Modifier
                    .fontFamily(FONT_FAMILY)
                    .fontSize(12.px)
                    .color(Theme.Muted.rgb)
                    .toAttrs()
            ) {
                Text(
                    if (lang == Language.ES) "Selecciona un gremio para ver detalles"
                    else "Select a guild to inspect banner"
                )
            }
        }

        SimpleGrid(
            modifier = Modifier
                .fillMaxWidth()
                .gap(12.px),
            numColumns = numColumns(base = 1, sm = 2, md = 3, lg = 5)
        ) {
            Company.entries.forEach { company ->
                CompanyCard(
                    company = company,
                    selected = company == selectedCompany,
                    onSelect = { selectedCompany = company }
                )
            }
        }

        Row(
            modifier = Gw2FrameStyle.toModifier()
                .fillMaxWidth()
                .margin(top = 16.px)
                .padding(all = 20.px)
                .gap(16.px)
                .styleModifier {
                    property("flex-wrap", "wrap")
                },
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Span(
                    attrs = Modifier
                        .fontFamily(FONT_FAMILY)
                        .fontSize(12.px)
                        .color(Theme.Gold.rgb)
                        .styleModifier {
                            property("letter-spacing", "0.14em")
                            property("text-transform", "uppercase")
                        }
                        .toAttrs()
                ) {
                    Text(
                        if (lang == Language.ES) "Emblema de Gremio Seleccionado"
                        else "Selected Guild Emblem"
                    )
                }
                P(
                    attrs = Modifier
                        .margin(top = 4.px, bottom = 0.px)
                        .fontFamily(FONT_DISPLAY)
                        .fontSize(18.px)
                        .fontWeight(FontWeight.Bold)
                        .color(Theme.Secondary.rgb)
                        .toAttrs()
                ) {
                    Text("${selectedCompany.companyName} — ${selectedCompany.localizedRole(lang)}")
                }
            }
            P(
                attrs = Modifier
                    .margin(topBottom = 0.px)
                    .fontFamily(FONT_FAMILY)
                    .fontSize(14.px)
                    .color(Theme.PrimaryGlow.rgb)
                    .toAttrs()
            ) {
                Text(selectedCompany.localizedSummary(lang))
            }
        }
    }
}
