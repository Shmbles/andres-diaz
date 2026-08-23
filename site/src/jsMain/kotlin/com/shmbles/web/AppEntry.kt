package com.shmbles.web

import androidx.compose.runtime.*
import com.shmbles.web.models.Theme
import com.shmbles.web.util.Constants.FONT_FAMILY
import com.varabyte.kobweb.compose.css.ScrollBehavior
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.core.App
import com.varabyte.kobweb.silk.SilkApp
import com.varabyte.kobweb.silk.components.layout.Surface
import com.varabyte.kobweb.silk.init.InitSilk
import com.varabyte.kobweb.silk.init.InitSilkContext
import com.varabyte.kobweb.silk.init.registerStyleBase
import com.varabyte.kobweb.silk.style.common.SmoothColorStyle
import com.varabyte.kobweb.silk.style.toModifier
import org.jetbrains.compose.web.css.*

@InitSilk
fun initSilk(ctx: InitSilkContext) {
    ctx.stylesheet.registerStyleBase("html") {
        Modifier
            .scrollBehavior(ScrollBehavior.Smooth)
            .backgroundColor(Theme.Background.rgb)
            .color(Theme.Secondary.rgb)
    }
    ctx.stylesheet.registerStyleBase("body") {
        Modifier
            .backgroundColor(Theme.Background.rgb)
            .color(Theme.Secondary.rgb)
            .fontFamily(FONT_FAMILY)
    }
}

@App
@Composable
fun AppEntry(content: @Composable () -> Unit) {
    SilkApp {
        Surface(
            SmoothColorStyle.toModifier()
                .minHeight(100.vh)
                .backgroundColor(Theme.Background.rgb)
                .color(Theme.Secondary.rgb)
        ) {
            content()
        }
    }
}
