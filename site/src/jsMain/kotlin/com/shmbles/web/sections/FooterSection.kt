package com.shmbles.web.sections

import androidx.compose.runtime.Composable
import com.shmbles.web.models.Language
import com.shmbles.web.models.LocalLanguage
import com.shmbles.web.models.Section
import com.shmbles.web.models.Theme
import com.shmbles.web.styles.FooterLinkStyle
import com.shmbles.web.styles.SocialLinkStyle
import com.shmbles.web.util.Constants.EMAIL
import com.shmbles.web.util.Constants.FONT_FAMILY
import com.shmbles.web.util.Constants.GITHUB_PROJECTS
import com.shmbles.web.util.Constants.LINKEDIN
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.css.TextAlign
import com.varabyte.kobweb.compose.css.TextDecorationLine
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
import com.varabyte.kobweb.silk.components.icons.fa.FaEnvelope
import com.varabyte.kobweb.silk.components.icons.fa.FaGithub
import com.varabyte.kobweb.silk.components.icons.fa.FaLinkedin
import com.varabyte.kobweb.silk.components.icons.fa.IconSize
import com.varabyte.kobweb.silk.components.navigation.Link
import com.varabyte.kobweb.silk.style.breakpoint.Breakpoint
import com.varabyte.kobweb.silk.style.toModifier
import com.varabyte.kobweb.silk.theme.breakpoint.rememberBreakpoint
import org.jetbrains.compose.web.css.percent
import org.jetbrains.compose.web.css.px
import org.jetbrains.compose.web.dom.P
import org.jetbrains.compose.web.dom.Text

@Composable
fun FooterSection() {
    val breakpoint = rememberBreakpoint()
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .backgroundColor(Theme.ObsidianTrack.rgb)
            .padding(topBottom = if (breakpoint >= Breakpoint.MD) 48.px else 32.px)
            .styleModifier {
                property("border-top", "1px solid rgba(200, 162, 88, 0.28)")
            },
        contentAlignment = Alignment.Center
    ) {
        FooterContent(breakpoint)
    }
}

@Composable
fun FooterContent(breakpoint: Breakpoint) {
    val lang = LocalLanguage.current

    Column(
        modifier = Modifier
            .fillMaxWidth(if (breakpoint >= Breakpoint.MD) 84.percent else 92.percent)
            .maxWidth(1200.px),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier
                .margin(bottom = 20.px)
                .gap(24.px),
            horizontalArrangement = Arrangement.Center
        ) {
            Link(
                modifier = Modifier.ariaLabel("GitHub Repositories"),
                path = GITHUB_PROJECTS,
                openExternalLinksStrategy = OpenLinkStrategy.IN_NEW_TAB
            ) {
                FaGithub(
                    modifier = SocialLinkStyle.toModifier(),
                    size = IconSize.LG
                )
            }
            Link(
                modifier = Modifier.ariaLabel("LinkedIn Profile"),
                path = LINKEDIN,
                openExternalLinksStrategy = OpenLinkStrategy.IN_NEW_TAB
            ) {
                FaLinkedin(
                    modifier = SocialLinkStyle.toModifier(),
                    size = IconSize.LG
                )
            }
            Link(
                modifier = Modifier.ariaLabel("Email Andres Diaz"),
                path = "mailto:$EMAIL"
            ) {
                FaEnvelope(
                    modifier = SocialLinkStyle.toModifier(),
                    size = IconSize.LG
                )
            }
        }

        Row(
            modifier = Modifier
                .styleModifier { property("flex-wrap", "wrap") }
                .gap(20.px)
                .margin(bottom = 20.px),
            horizontalArrangement = Arrangement.Center
        ) {
            Section.entries.forEach { section ->
                Link(
                    modifier = FooterLinkStyle.toModifier()
                        .fontFamily(FONT_FAMILY)
                        .fontSize(13.px)
                        .fontWeight(FontWeight.Medium)
                        .textDecorationLine(TextDecorationLine.None)
                        .styleModifier {
                            property("letter-spacing", "0.08em")
                            property("text-transform", "uppercase")
                        },
                    path = section.path,
                    text = section.localizedTitle(lang)
                )
            }
        }

        Box(
            modifier = Modifier
                .fillMaxWidth(if (breakpoint >= Breakpoint.MD) 50.percent else 80.percent)
                .height(1.px)
                .margin(bottom = 18.px)
                .styleModifier {
                    property("background", "linear-gradient(90deg, transparent 0%, rgba(200,162,88,0.4) 50%, transparent 100%)")
                }
        )

        val currentYear = kotlin.js.Date().getFullYear()
        P(
            attrs = Modifier
                .margin(top = 0.px, bottom = 6.px)
                .fontFamily(FONT_FAMILY)
                .fontSize(13.px)
                .fontWeight(FontWeight.Normal)
                .color(Theme.Muted.rgb)
                .textAlign(TextAlign.Center)
                .toAttrs()
        ) {
            Text(
                if (lang == Language.ES) "© $currentYear Andres Diaz · Forjado con Kotlin y Kobweb"
                else "© $currentYear Andres Diaz · Forged with Kotlin & Kobweb"
            )
        }

        P(
            attrs = Modifier
                .margin(topBottom = 0.px)
                .fontFamily(FONT_FAMILY)
                .fontSize(12.px)
                .fontWeight(FontWeight.Normal)
                .color(Theme.Muted.rgb)
                .opacity(75.percent)
                .textAlign(TextAlign.Center)
                .toAttrs()
        ) {
            Text(
                if (lang == Language.ES) {
                    "Estética visual inspirada en Guild Wars 2 · Tributo fan-made, sin afiliación con ArenaNet ni NCSOFT."
                } else {
                    "UI aesthetics inspired by Guild Wars 2 · Fan-crafted tribute, not affiliated with ArenaNet or NCSOFT."
                }
            )
        }
    }
}
