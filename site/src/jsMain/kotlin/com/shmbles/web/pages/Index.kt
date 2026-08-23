package com.shmbles.web.pages

import androidx.compose.runtime.*
import com.shmbles.web.components.AchievementToast
import com.shmbles.web.components.BackToTopButton
import com.shmbles.web.components.ExplorationXpBar
import com.shmbles.web.components.OverflowMenu
import com.shmbles.web.components.WaypointPalette
import com.shmbles.web.models.Language
import com.shmbles.web.models.LocalLanguage
import com.shmbles.web.models.Theme
import com.shmbles.web.sections.*
import com.varabyte.kobweb.compose.foundation.layout.Arrangement
import com.varabyte.kobweb.compose.foundation.layout.Box
import com.varabyte.kobweb.compose.foundation.layout.Column
import com.varabyte.kobweb.compose.ui.Alignment
import com.varabyte.kobweb.compose.ui.Modifier
import com.varabyte.kobweb.compose.ui.modifiers.backgroundColor
import com.varabyte.kobweb.compose.ui.modifiers.fillMaxSize
import com.varabyte.kobweb.core.Page
import kotlinx.browser.window
import org.w3c.dom.events.EventListener
import org.w3c.dom.events.KeyboardEvent

private const val LANG_STORAGE_KEY = "portfolio_lang"

private fun loadInitialLanguage(): Language {
    return try {
        when (window.localStorage.getItem(LANG_STORAGE_KEY)) {
            Language.ES.code -> Language.ES
            else -> Language.EN
        }
    } catch (_: Throwable) {
        Language.EN
    }
}

private fun persistLanguage(lang: Language) {
    try {
        window.localStorage.setItem(LANG_STORAGE_KEY, lang.code)
    } catch (_: Throwable) {
        // Ignore storage errors in restricted contexts
    }
}

@Page
@Composable
fun HomePage() {
    var menuOpened by remember { mutableStateOf(false) }
    var paletteOpened by remember { mutableStateOf(false) }
    var language by remember { mutableStateOf(loadInitialLanguage()) }

    val toggleLanguage = {
        val next = language.toggled()
        language = next
        persistLanguage(next)
    }

    DisposableEffect(Unit) {
        val shortcutListener = EventListener { event ->
            val keyEvent = event as? KeyboardEvent
            if (keyEvent != null && (keyEvent.metaKey || keyEvent.ctrlKey) && keyEvent.key.lowercase() == "k") {
                keyEvent.preventDefault()
                paletteOpened = !paletteOpened
            }
        }
        window.addEventListener("keydown", shortcutListener)
        onDispose {
            window.removeEventListener("keydown", shortcutListener)
        }
    }

    CompositionLocalProvider(LocalLanguage provides language) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .backgroundColor(Theme.Background.rgb)
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Top,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                MainSection(
                    onMenuClicked = { menuOpened = true },
                    onToggleLanguage = toggleLanguage,
                    onOpenPalette = { paletteOpened = true }
                )
                AboutSection()
                ServiceSection()
                ArmorySection()
                CompaniesSection()
                FooterSection()
            }
            ExplorationXpBar()
            AchievementToast()
            BackToTopButton()
            if (menuOpened) {
                OverflowMenu(
                    onMenuClosed = { menuOpened = false },
                    onToggleLanguage = toggleLanguage
                )
            }
            if (paletteOpened) {
                WaypointPalette(
                    onClose = { paletteOpened = false },
                    onToggleLanguage = toggleLanguage
                )
            }
        }
    }
}
