package com.shmbles.web.components

import androidx.compose.runtime.Composable
import com.shmbles.web.models.Theme
import com.shmbles.web.styles.SocialLinkStyle
import com.shmbles.web.util.Constants.GITHUB_PROJECTS
import com.shmbles.web.util.Constants.LINKEDIN
import com.varabyte.kobweb.compose.foundation.layout.Arrangement
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.ui.Alignment
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.styleModifier
import com.varabyte.kobweb.navigation.OpenLinkStrategy
import com.varabyte.kobweb.silk.components.icons.fa.FaGithub
import com.varabyte.kobweb.silk.components.icons.fa.FaLinkedin
import com.varabyte.kobweb.silk.components.icons.fa.IconSize
import com.varabyte.kobweb.silk.components.navigation.Link
import com.varabyte.kobweb.silk.style.toModifier
import org.jetbrains.compose.web.css.px

@Composable
fun SocialBar() {
    Column(
        modifier = Modifier
            .margin(right = 24.px)
            .padding(topBottom = 20.px)
            .minWidth(44.px)
            .backgroundColor(Theme.Surface.rgb)
            .styleModifier {
                property("border", "1px solid rgba(200, 162, 88, 0.35)")
                property("box-shadow", "0 10px 24px rgba(0, 0, 0, 0.4)")
            },
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        SocialLinks()
    }
}

@Composable
private fun SocialLinks() {
    Link(
        modifier = Modifier.ariaLabel("GitHub Repositories"),
        path = GITHUB_PROJECTS,
        openExternalLinksStrategy = OpenLinkStrategy.IN_NEW_TAB
    ) {
        FaGithub(
            modifier = SocialLinkStyle.toModifier().margin(bottom = 28.px),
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
}
