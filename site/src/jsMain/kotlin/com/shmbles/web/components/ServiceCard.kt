package com.shmbles.web.components

import androidx.compose.runtime.Composable
import com.shmbles.web.models.Service
import com.shmbles.web.models.Theme
import com.shmbles.web.styles.ServiceCardStyle
import com.shmbles.web.util.Constants.FONT_DISPLAY
import com.shmbles.web.util.Constants.FONT_FAMILY
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.foundation.layout.Box
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.styleModifier
import com.varabyte.kobweb.compose.ui.toAttrs
import com.varabyte.kobweb.silk.components.graphics.Image
import com.varabyte.kobweb.silk.style.toModifier
import org.jetbrains.compose.web.css.LineStyle
import org.jetbrains.compose.web.css.px
import org.jetbrains.compose.web.dom.P
import org.jetbrains.compose.web.dom.Text

@Composable
fun ServiceCard(service: Service) {
    Column(
        modifier = ServiceCardStyle.toModifier()
            .fillMaxWidth()
            .padding(all = 20.px)
    ) {
        Box(
            modifier = Modifier
                .classNames("service-icon-box")
                .padding(all = 10.px)
                .margin(bottom = 16.px)
                .border(
                    width = 1.px,
                    style = LineStyle.Solid,
                    color = Theme.Gold.rgb
                )
        ) {
            Image(
                modifier = Modifier
                    .size(36.px)
                    .styleModifier {
                        property("filter", "brightness(0) invert(88%) sepia(24%) saturate(600%) hue-rotate(5deg)")
                    },
                src = service.icon,
                alt = service.imageDesc
            )
        }
        P(
            attrs = Modifier
                .fillMaxWidth()
                .margin(top = 0.px, bottom = 8.px)
                .fontFamily(FONT_DISPLAY)
                .fontSize(17.px)
                .fontWeight(FontWeight.Bold)
                .color(Theme.Gold.rgb)
                .toAttrs()
        ) {
            Text(service.title)
        }
        P(
            attrs = Modifier
                .fillMaxWidth()
                .margin(top = 0.px, bottom = 0.px)
                .fontFamily(FONT_FAMILY)
                .fontSize(14.px)
                .fontWeight(FontWeight.Normal)
                .color(Theme.Muted.rgb)
                .styleModifier {
                    property("line-height", "1.6")
                }
                .toAttrs()
        ) {
            Text(service.description)
        }
    }
}
