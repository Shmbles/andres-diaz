package com.shmbles.web.styles

import com.varabyte.kobweb.compose.css.Transition
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.opacity
import com.varabyte.kobweb.compose.ui.modifiers.transition
import com.varabyte.kobweb.compose.ui.styleModifier
import com.varabyte.kobweb.silk.style.CssStyle
import com.varabyte.kobweb.silk.style.selectors.hover
import org.jetbrains.compose.web.css.ms
import org.jetbrains.compose.web.css.percent

val AboutImageStyle = CssStyle {
    base {
        Modifier
            .styleModifier { property("filter", "saturate(92%)") }
            .transition(Transition.of(property = "filter", duration = 220.ms))
    }
    hover {
        Modifier.styleModifier { property("filter", "saturate(106%)") }
    }
}

val AboutTextStyle = CssStyle {
    base {
        Modifier
            .opacity(92.percent)
            .transition(Transition.of(property = "opacity", duration = 200.ms))
    }
    hover {
        Modifier.opacity(100.percent)
    }
}
