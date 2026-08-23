package com.shmbles.web.components

import androidx.compose.runtime.*
import com.shmbles.web.models.Language
import com.shmbles.web.models.LocalLanguage
import com.shmbles.web.models.Section
import com.shmbles.web.models.Theme
import com.shmbles.web.styles.Gw2FrameStyle
import com.shmbles.web.util.Constants
import com.shmbles.web.util.Constants.EMAIL
import com.shmbles.web.util.Constants.FONT_DISPLAY
import com.shmbles.web.util.Constants.FONT_FAMILY
import com.shmbles.web.util.Constants.GITHUB_PROJECTS
import com.shmbles.web.util.Constants.LINKEDIN
import com.varabyte.kobweb.compose.css.Cursor
import com.varabyte.kobweb.compose.css.FontWeight
import com.varabyte.kobweb.compose.foundation.layout.Arrangement
import com.varabyte.kobweb.compose.foundation.layout.Box
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.foundation.layout.Row
import com.varabyte.kobweb.compose.ui.Alignment
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.graphics.Color.Companion.argb
import com.varabyte.kobweb.compose.ui.modifiers.*
import com.varabyte.kobweb.compose.ui.styleModifier
import com.varabyte.kobweb.compose.ui.toAttrs
import com.varabyte.kobweb.silk.style.toModifier
import kotlinx.browser.document
import kotlinx.browser.window
import org.jetbrains.compose.web.attributes.placeholder
import org.jetbrains.compose.web.css.percent
import org.jetbrains.compose.web.css.px
import org.jetbrains.compose.web.css.vh
import org.jetbrains.compose.web.dom.Span
import org.jetbrains.compose.web.dom.Text
import org.jetbrains.compose.web.dom.TextInput
import org.w3c.dom.events.EventListener
import org.w3c.dom.events.KeyboardEvent

private data class WaypointAction(
    val id: String,
    val label: String,
    val badge: String,
    val keywords: String,
    val execute: () -> Unit
)

@Composable
fun WaypointPalette(
    onClose: () -> Unit,
    onToggleLanguage: () -> Unit
) {
    val lang = LocalLanguage.current
    var query by remember { mutableStateOf("") }

    DisposableEffect(Unit) {
        document.body?.style?.setProperty("overflow", "hidden")
        val listener = EventListener { event ->
            val keyEvent = event as? KeyboardEvent
            if (keyEvent?.key == "Escape") {
                onClose()
            }
        }
        window.addEventListener("keydown", listener)
        onDispose {
            document.body?.style?.removeProperty("overflow")
            window.removeEventListener("keydown", listener)
        }
    }

    val actions = remember(lang) {
        val sectionActions = Section.entries.map { section ->
            WaypointAction(
                id = "nav-${section.id}",
                label = if (lang == Language.ES) "Ir a ${section.localizedTitle(lang)}" else "Jump to ${section.localizedTitle(lang)}",
                badge = section.path,
                keywords = "${section.title} ${section.titleEs} ${section.subtitle} ${section.subtitleEs}",
                execute = {
                    onClose()
                    document.getElementById(section.id)?.scrollIntoView()
                        ?: run { window.location.hash = section.path }
                }
            )
        }
        val utilityActions = listOf(
            WaypointAction(
                id = "toggle-lang",
                label = if (lang == Language.ES) "Cambiar idioma a Inglés (EN)" else "Switch language to Spanish (ES)",
                badge = "EN / ES",
                keywords = "language idioma english spanish español en es",
                execute = {
                    onToggleLanguage()
                    onClose()
                }
            ),
            WaypointAction(
                id = "copy-email",
                label = if (lang == Language.ES) "Copiar email ($EMAIL)" else "Copy email ($EMAIL)",
                badge = "Email",
                keywords = "email mail correo contacto contact",
                execute = {
                    try {
                        window.navigator.clipboard.writeText(EMAIL)
                    } catch (_: Throwable) {
                        // Ignore clipboard restriction
                    }
                    onClose()
                }
            ),
            WaypointAction(
                id = "download-cv",
                label = if (lang == Language.ES) "Abrir CV en Español (PDF)" else "Open English CV (PDF)",
                badge = "PDF",
                keywords = "cv resume pdf hoja de vida curriculum",
                execute = {
                    window.open(Constants.cvPdf(lang), "_blank")
                    onClose()
                }
            ),
            WaypointAction(
                id = "open-linkedin",
                label = if (lang == Language.ES) "Abrir perfil de LinkedIn" else "Open LinkedIn profile",
                badge = "External",
                keywords = "linkedin hire social network",
                execute = {
                    window.open(LINKEDIN, "_blank")
                    onClose()
                }
            ),
            WaypointAction(
                id = "open-github",
                label = if (lang == Language.ES) "Abrir repositorios de GitHub" else "Open GitHub repositories",
                badge = "External",
                keywords = "github code repos open source",
                execute = {
                    window.open(GITHUB_PROJECTS, "_blank")
                    onClose()
                }
            )
        )
        sectionActions + utilityActions
    }

    val filtered = remember(query, actions) {
        val q = query.trim().lowercase()
        if (q.isEmpty()) actions
        else actions.filter {
            it.label.lowercase().contains(q) ||
                it.keywords.lowercase().contains(q) ||
                it.badge.lowercase().contains(q)
        }
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.vh)
            .backgroundColor(argb(a = 0.72f, r = 0.0f, g = 0.0f, b = 0.0f))
            .padding(top = 80.px, leftRight = 16.px)
            .styleModifier {
                property("position", "fixed")
                property("top", "0")
                property("left", "0")
                property("z-index", "100001")
                property("backdrop-filter", "blur(4px)")
            }
            .onClick { onClose() },
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Gw2FrameStyle.toModifier()
                .fillMaxWidth()
                .maxWidth(520.px)
                .padding(all = 18.px)
                .onClick { it.stopPropagation() }
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .margin(bottom = 12.px),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Span(
                    attrs = Modifier
                        .fontFamily(FONT_DISPLAY)
                        .fontSize(13.px)
                        .fontWeight(FontWeight.Bold)
                        .color(Theme.Gold.rgb)
                        .styleModifier {
                            property("letter-spacing", "0.14em")
                            property("text-transform", "uppercase")
                        }
                        .toAttrs()
                ) {
                    Text(if (lang == Language.ES) "✦ Waypoint Rápido" else "✦ Fast Travel Waypoint")
                }
                Span(
                    attrs = Modifier
                        .fontFamily("ui-monospace, SFMono-Regular, Menlo, monospace")
                        .fontSize(11.px)
                        .color(Theme.Muted.rgb)
                        .cursor(Cursor.Pointer)
                        .onClick { onClose() }
                        .toAttrs()
                ) {
                    Text("ESC")
                }
            }

            TextInput(
                value = query,
                attrs = Modifier
                    .id("waypoint-input")
                    .fillMaxWidth()
                    .margin(bottom = 14.px)
                    .padding(leftRight = 12.px, topBottom = 10.px)
                    .backgroundColor(Theme.ObsidianTrack.rgb)
                    .color(Theme.Secondary.rgb)
                    .fontFamily(FONT_FAMILY)
                    .fontSize(14.px)
                    .styleModifier {
                        property("border", "1px solid rgba(200, 162, 88, 0.45)")
                        property("outline", "none")
                    }
                    .toAttrs {
                        placeholder(
                            if (lang == Language.ES) "Buscar sección, CV, email, idioma..."
                            else "Search section, CV, email, language..."
                        )
                        onInput { query = it.value }
                        onKeyDown { event ->
                            if (event.key == "Enter") {
                                filtered.firstOrNull()?.execute?.invoke()
                            }
                        }
                        ref { el ->
                            el.focus()
                            onDispose {}
                        }
                    }
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .gap(6.px)
                    .styleModifier {
                        property("max-height", "320px")
                        property("overflow-y", "auto")
                    }
            ) {
                if (filtered.isEmpty()) {
                    Span(
                        attrs = Modifier
                            .padding(all = 12.px)
                            .fontFamily(FONT_FAMILY)
                            .fontSize(13.px)
                            .color(Theme.Muted.rgb)
                            .toAttrs()
                    ) {
                        Text(if (lang == Language.ES) "Sin resultados para \"$query\"" else "No waypoints matching \"$query\"")
                    }
                } else {
                    filtered.forEach { action ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(leftRight = 12.px, topBottom = 9.px)
                                .backgroundColor(Theme.ObsidianTrack.rgb)
                                .cursor(Cursor.Pointer)
                                .role("button")
                                .tabIndex(0)
                                .styleModifier {
                                    property("border", "1px solid rgba(255, 255, 255, 0.08)")
                                }
                                .onClick { action.execute() }
                                .onKeyDown { event ->
                                    if (event.key == "Enter") {
                                        event.preventDefault()
                                        action.execute()
                                    }
                                },
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Span(
                                attrs = Modifier
                                    .fontFamily(FONT_FAMILY)
                                    .fontSize(13.px)
                                    .color(Theme.Secondary.rgb)
                                    .toAttrs()
                            ) {
                                Text("▸ ${action.label}")
                            }
                            Span(
                                attrs = Modifier
                                    .fontFamily("ui-monospace, SFMono-Regular, Menlo, monospace")
                                    .fontSize(11.px)
                                    .color(Theme.PrimaryGlow.rgb)
                                    .toAttrs()
                            ) {
                                Text(action.badge)
                            }
                        }
                    }
                }
            }
        }
    }
}
