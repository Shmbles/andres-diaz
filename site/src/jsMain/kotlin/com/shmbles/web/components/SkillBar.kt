package com.shmbles.web.components

import androidx.compose.runtime.*
import com.shmbles.web.models.Theme
import com.shmbles.web.util.Constants.FONT_FAMILY
import com.shmbles.web.util.animateNumbers
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.css.Transition
import com.varabyte.kobweb.compose.foundation.layout.Arrangement
import com.varabyte.kobweb.compose.foundation.layout.Box
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.foundation.layout.Row
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.styleModifier
import com.varabyte.kobweb.compose.ui.toAttrs
import kotlinx.coroutines.delay
import org.jetbrains.compose.web.css.*
import org.jetbrains.compose.web.dom.P
import org.jetbrains.compose.web.dom.Text

@Composable
fun SkillBar(
    title: String,
    index: Int,
    progressBarHeight: CSSSizeValue<CSSUnit.px> = 8.px,
    percentage: CSSSizeValue<CSSUnit.percent> = 50.percent,
    animated: Boolean
) {
    var animatedPercentage by remember { mutableStateOf(0) }

    LaunchedEffect(animated) {
        if (animated) {
            delay(index * 100L)
            animateNumbers(
                number = percentage.value.toInt(),
                delay = 12L,
                onUpdate = { animatedPercentage = it }
            )
        } else {
            animatedPercentage = 0
        }
    }

    val fillGradient = when (index % 3) {
        0 -> "linear-gradient(90deg, #00A78E 0%, #4DE4CB 100%)"
        1 -> "linear-gradient(90deg, #B8292F 0%, #E05258 100%)"
        else -> "linear-gradient(90deg, #C8A258 0%, #EBD093 100%)"
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .margin(bottom = 12.px)
            .padding(topBottom = 2.px)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .margin(bottom = 6.px),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            P(
                attrs = Modifier
                    .margin(topBottom = 0.px)
                    .fontFamily(FONT_FAMILY)
                    .fontSize(14.px)
                    .fontWeight(FontWeight.Medium)
                    .color(Theme.Secondary.rgb)
                    .toAttrs()
            ) {
                Text(title)
            }
            P(
                attrs = Modifier
                    .margin(topBottom = 0.px)
                    .fontFamily("ui-monospace, SFMono-Regular, Menlo, Monaco, Consolas, monospace")
                    .fontSize(14.px)
                    .fontWeight(FontWeight.SemiBold)
                    .color(Theme.Gold.rgb)
                    .toAttrs()
            ) {
                Text("$animatedPercentage%")
            }
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(progressBarHeight)
                .backgroundColor(Theme.ObsidianTrack.rgb)
                .styleModifier {
                    property("border", "1px solid rgba(200, 162, 88, 0.30)")
                }
        ) {
            Box(
                modifier = Modifier
                    .width(if (animated) percentage else 0.percent)
                    .height(progressBarHeight)
                    .transition(
                        Transition.of(
                            property = "width",
                            duration = 800.ms,
                            delay = (index * 100).ms
                        )
                    )
                    .styleModifier {
                        property("background", fillGradient)
                    }
            )
        }
    }
}
