package com.shmbles.web.components

import androidx.compose.runtime.Composable
import com.shmbles.web.models.LocalLanguage
import com.shmbles.web.models.Section
import com.shmbles.web.models.Theme
import com.shmbles.web.util.Constants.FONT_DISPLAY
import com.shmbles.web.util.Constants.FONT_FAMILY
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.css.TextAlign
import com.varabyte.kobweb.compose.foundation.layout.Box
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.ui.Alignment
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.styleModifier
import com.varabyte.kobweb.compose.ui.toAttrs
import org.jetbrains.compose.web.css.px
import org.jetbrains.compose.web.dom.H2
import org.jetbrains.compose.web.dom.P
import org.jetbrains.compose.web.dom.Text

@Composable
fun SectionTitle(
    modifier: Modifier = Modifier,
    section: Section,
    alignment: Alignment.Horizontal = Alignment.Start
) {
    val lang = LocalLanguage.current
    val textAlign = when (alignment) {
        is Alignment.CenterHorizontally -> TextAlign.Center
        is Alignment.End -> TextAlign.End
        else -> TextAlign.Start
    }

    Column(modifier = modifier, horizontalAlignment = alignment) {
        P(
            attrs = Modifier
                .fillMaxWidth()
                .textAlign(textAlign)
                .margin(top = 0.px, bottom = 4.px)
                .fontFamily(FONT_FAMILY)
                .fontSize(13.px)
                .fontWeight(FontWeight.SemiBold)
                .color(Theme.PrimaryGlow.rgb)
                .styleModifier {
                    property("letter-spacing", "0.20em")
                    property("text-transform", "uppercase")
                }
                .toAttrs()
        ) {
            Text(section.localizedTitle(lang))
        }
        H2(
            attrs = Modifier
                .fillMaxWidth()
                .textAlign(textAlign)
                .margin(bottom = 12.px, top = 0.px)
                .fontFamily(FONT_DISPLAY)
                .fontSize(32.px)
                .fontWeight(FontWeight.Bold)
                .color(Theme.Gold.rgb)
                .toAttrs()
        ) {
            Text(section.localizedSubtitle(lang))
        }
        Box(
            modifier = Modifier
                .height(2.px)
                .width(88.px)
                .styleModifier {
                    property("background", "linear-gradient(90deg, #C8A258 0%, #00A78E 100%)")
                }
        )
    }
}
