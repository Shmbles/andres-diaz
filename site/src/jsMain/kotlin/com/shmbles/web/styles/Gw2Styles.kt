package com.shmbles.web.styles

import com.shmbles.web.models.Theme
import com.varabyte.kobweb.compose.css.TextDecorationLine
import com.varabyte.kobweb.compose.css.Transition
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.graphics.Colors
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.styleModifier
import com.varabyte.kobweb.silk.style.CssStyle
import com.varabyte.kobweb.silk.style.selectors.anyLink
import com.varabyte.kobweb.silk.style.selectors.hover
import org.jetbrains.compose.web.css.LineStyle
import org.jetbrains.compose.web.css.ms
import org.jetbrains.compose.web.css.px

val Gw2FrameStyle = CssStyle {
    base {
        Modifier
            .styleModifier {
                property("background", "linear-gradient(180deg, rgba(29,34,43,0.96) 0%, rgba(18,21,28,0.98) 100%)")
                property("border", "1px solid rgba(200,162,88,0.38)")
                property(
                    "box-shadow",
                    "inset 0 1px 0 rgba(200,162,88,0.22), 0 14px 36px rgba(0,0,0,0.55)"
                )
            }
    }
}

val Gw2BrushButtonStyle = CssStyle {
    base {
        Modifier
            .color(Colors.White)
            .textDecorationLine(TextDecorationLine.None)
            .styleModifier {
                property("background", "linear-gradient(90deg, #9E1F24 0%, #C63339 50%, #9E1F24 100%)")
                property("border", "1px solid #E0BE79")
                property("box-shadow", "0 4px 16px rgba(184, 41, 47, 0.45)")
                property("clip-path", "polygon(10px 0%, 100% 0%, calc(100% - 10px) 100%, 0% 100%)")
                property("transition", "transform 180ms ease, filter 180ms ease")
            }
    }
    anyLink {
        Modifier
            .color(Colors.White)
            .textDecorationLine(TextDecorationLine.None)
    }
    hover {
        Modifier
            .color(Colors.White)
            .textDecorationLine(TextDecorationLine.None)
            .styleModifier {
                property("transform", "translateY(-1px)")
                property("filter", "brightness(1.12)")
            }
    }
}

val Gw2SecondaryButtonStyle = CssStyle {
    base {
        Modifier
            .backgroundColor(Theme.Surface.rgb)
            .color(Theme.GoldSoft.rgb)
            .textDecorationLine(TextDecorationLine.None)
            .styleModifier {
                property("border", "1px solid rgba(200,162,88,0.5)")
                property("transition", "border-color 180ms ease, color 180ms ease")
            }
    }
    anyLink {
        Modifier
            .color(Theme.GoldSoft.rgb)
            .textDecorationLine(TextDecorationLine.None)
    }
    hover {
        Modifier
            .color(Theme.Secondary.rgb)
            .textDecorationLine(TextDecorationLine.None)
            .styleModifier {
                property("border-color", "#C8A258")
            }
    }
}

val Gw2TraitNodeStyle = CssStyle {
    base {
        Modifier
            .size(48.px)
            .backgroundColor(Theme.Surface.rgb)
            .border(width = 1.px, style = LineStyle.Solid, color = Theme.Gold.rgb)
            .transition(Transition.of(property = "transform", duration = 180.ms))
            .styleModifier {
                property("transform", "rotate(45deg)")
                property("border-color", "rgba(200,162,88,0.5)")
            }
    }
    hover {
        Modifier.styleModifier {
            property("transform", "rotate(45deg) scale(1.08)")
            property("border-color", "#4DE4CB")
        }
    }
}
