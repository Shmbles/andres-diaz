package com.shmbles.web.components

import androidx.compose.runtime.Composable
import com.shmbles.web.models.Company
import com.shmbles.web.models.Language
import com.shmbles.web.models.LocalLanguage
import com.shmbles.web.models.LogoTreatment
import com.shmbles.web.models.Theme
import com.shmbles.web.styles.CompanyCardStyle
import com.shmbles.web.util.Constants.FONT_DISPLAY
import com.shmbles.web.util.Constants.FONT_FAMILY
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
import com.varabyte.kobweb.silk.components.graphics.Image
import com.varabyte.kobweb.silk.style.toModifier
import org.jetbrains.compose.web.css.px
import org.jetbrains.compose.web.dom.P
import org.jetbrains.compose.web.dom.Span
import org.jetbrains.compose.web.dom.Text

@Composable
fun CompanyCard(
    modifier: Modifier = Modifier,
    company: Company,
    selected: Boolean = false,
    onSelect: (() -> Unit)? = null
) {
    val lang = LocalLanguage.current

    Column(
        modifier = CompanyCardStyle.toModifier()
            .then(modifier)
            .fillMaxWidth()
            .padding(all = 16.px)
            .cursor(if (onSelect != null) Cursor.Pointer else Cursor.Default)
            .styleModifier {
                if (selected) {
                    property("opacity", "1")
                    property("background-color", "#1D222B")
                    property("border", "1px solid #C8A258")
                    property("box-shadow", "0 0 18px rgba(200, 162, 88, 0.22)")
                }
            }
            .onClick { onSelect?.invoke() },
        horizontalAlignment = Alignment.Start
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .margin(bottom = 12.px),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Span(
                attrs = Modifier
                    .fontFamily("ui-monospace, SFMono-Regular, Menlo, monospace")
                    .fontSize(12.px)
                    .color(Theme.PrimaryGlow.rgb)
                    .toAttrs()
            ) {
                Text("0${company.ordinal + 1}")
            }
            if (company.isCurrent) {
                Span(
                    attrs = Modifier
                        .fontFamily(FONT_FAMILY)
                        .fontSize(12.px)
                        .fontWeight(FontWeight.SemiBold)
                        .color(Theme.Gold.rgb)
                        .toAttrs()
                ) {
                    Text(if (lang == Language.ES) "★ Actual" else "★ Current")
                }
            }
        }

        Box(
            modifier = Modifier
                .height(60.px)
                .fillMaxWidth()
                .margin(bottom = 12.px)
                .padding(leftRight = 10.px, topBottom = 6.px)
                .borderRadius(r = 4.px)
                .backgroundColor(Theme.ObsidianTrack.rgb)
                .styleModifier {
                    property("border", "1px solid rgba(200, 162, 88, 0.22)")
                },
            contentAlignment = Alignment.Center
        ) {
            Image(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(44.px)
                    .objectFit(ObjectFit.Contain)
                    .styleModifier {
                        when (company.logoTreatment) {
                            LogoTreatment.NativeDark -> Unit
                            LogoTreatment.DarkBgBlend -> {
                                property("mix-blend-mode", "lighten")
                            }
                            LogoTreatment.InvertLightBg -> {
                                property("filter", "invert(1) hue-rotate(180deg) brightness(1.06)")
                                property("mix-blend-mode", "screen")
                            }
                            LogoTreatment.GoldEngraved -> {
                                property("filter", "brightness(0) invert(92%) sepia(16%) saturate(400%) hue-rotate(8deg)")
                            }
                        }
                    },
                src = company.logo,
                description = "${company.companyName} Logo"
            )
        }

        P(
            attrs = Modifier
                .margin(top = 0.px, bottom = 2.px)
                .fontFamily(FONT_DISPLAY)
                .fontSize(16.px)
                .fontWeight(FontWeight.Bold)
                .color(Theme.Secondary.rgb)
                .toAttrs()
        ) {
            Text(company.companyName)
        }

        P(
            attrs = Modifier
                .margin(top = 0.px, bottom = 0.px)
                .fontFamily(FONT_FAMILY)
                .fontSize(13.px)
                .fontWeight(FontWeight.Normal)
                .color(Theme.Muted.rgb)
                .toAttrs()
        ) {
            Text(company.localizedRole(lang))
        }
    }
}
