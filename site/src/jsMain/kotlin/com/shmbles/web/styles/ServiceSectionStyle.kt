package com.shmbles.web.styles

import com.shmbles.web.models.Theme
import com.varabyte.kobweb.compose.css.Transition
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.backgroundColor
import com.varabyte.kobweb.compose.ui.modifiers.border
import com.varabyte.kobweb.compose.ui.modifiers.color
import com.varabyte.kobweb.compose.ui.modifiers.transition
import com.varabyte.kobweb.compose.ui.styleModifier
import com.varabyte.kobweb.silk.style.CssStyle
import com.varabyte.kobweb.silk.style.selectors.hover
import org.jetbrains.compose.web.css.LineStyle
import org.jetbrains.compose.web.css.ms
import org.jetbrains.compose.web.css.px

val ServiceCardStyle = CssStyle {
    base {
        Modifier
            .backgroundColor(Theme.Surface.rgb)
            .styleModifier {
                property("border", "1px solid rgba(200,162,88,0.35)")
                property("transition", "border-color 200ms ease, box-shadow 200ms ease")
            }
    }
    hover {
        Modifier
            .border(
                width = 1.px,
                style = LineStyle.Solid,
                color = Theme.Gold.rgb
            )
            .styleModifier {
                property("box-shadow", "0 0 20px rgba(0, 167, 142, 0.18)")
            }
    }

    cssRule(" > .service-icon-box") {
        Modifier
            .backgroundColor(Theme.ObsidianTrack.rgb)
            .transition(Transition.of(property = "background", duration = 200.ms))
    }

    cssRule(":hover > .service-icon-box") {
        Modifier.backgroundColor(Theme.SurfaceElevated.rgb)
    }

    cssRule(" > p") {
        Modifier.color(Theme.Secondary.rgb)
    }
}
