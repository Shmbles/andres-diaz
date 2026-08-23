package com.shmbles.web.styles

import com.shmbles.web.models.Theme
import com.varabyte.kobweb.compose.css.Transition
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.backgroundColor
import com.varabyte.kobweb.compose.ui.modifiers.opacity
import com.varabyte.kobweb.compose.ui.modifiers.transition
import com.varabyte.kobweb.compose.ui.styleModifier
import com.varabyte.kobweb.silk.style.CssStyle
import com.varabyte.kobweb.silk.style.selectors.hover
import org.jetbrains.compose.web.css.ms
import org.jetbrains.compose.web.css.percent

val CompanyCardStyle = CssStyle {
    base {
        Modifier
            .backgroundColor(Theme.Surface.rgb)
            .opacity(85.percent)
            .transition(Transition.of(property = "opacity", duration = 250.ms))
            .styleModifier {
                property("border", "1px solid rgba(255,255,255,0.10)")
                property("transition", "opacity 250ms ease, border-color 250ms ease, box-shadow 250ms ease")
            }
    }
    hover {
        Modifier
            .opacity(100.percent)
            .styleModifier {
                property("border-color", "rgba(200,162,88,0.6)")
            }
    }
}
