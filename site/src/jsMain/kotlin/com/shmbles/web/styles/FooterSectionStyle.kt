package com.shmbles.web.styles

import com.shmbles.web.models.Theme
import com.varabyte.kobweb.compose.css.Transition
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.color
import com.varabyte.kobweb.compose.ui.modifiers.transition
import com.varabyte.kobweb.silk.style.CssStyle
import com.varabyte.kobweb.silk.style.selectors.anyLink
import com.varabyte.kobweb.silk.style.selectors.hover
import org.jetbrains.compose.web.css.ms

val FooterLinkStyle = CssStyle {
    base {
        Modifier
            .color(Theme.Muted.rgb)
            .transition(Transition.of(property = "color", duration = 200.ms))
    }
    anyLink {
        Modifier.color(Theme.Muted.rgb)
    }
    hover {
        Modifier.color(Theme.Gold.rgb)
    }
}
