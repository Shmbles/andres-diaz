package com.shmbles.web

import com.shmbles.web.components.CompanyCard
import com.shmbles.web.components.SectionTitle
import com.shmbles.web.components.ServiceCard
import com.shmbles.web.components.SkillBar
import com.shmbles.web.models.Company
import com.shmbles.web.models.Section
import com.shmbles.web.models.Service
import com.shmbles.web.styles.CompanyCardStyle
import com.shmbles.web.styles.Gw2BrushButtonStyle
import com.shmbles.web.styles.Gw2FrameStyle
import com.shmbles.web.styles.Gw2SecondaryButtonStyle
import com.shmbles.web.styles.Gw2TraitNodeStyle
import com.shmbles.web.styles.ServiceCardStyle
import com.varabyte.kobweb.silk.init.initSilk
import com.varabyte.kobweb.silk.init.initSilkWidgets
import com.varabyte.kobweb.silk.init.initSilkWidgetsKobweb
import kotlinx.browser.document
import org.jetbrains.compose.web.css.percent
import org.jetbrains.compose.web.renderComposable
import org.w3c.dom.HTMLElement
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

class ComponentsTest {

    companion object {
        private var silkInitialized = false
    }

    private lateinit var root: HTMLElement

    @BeforeTest
    fun setup() {
        if (!silkInitialized) {
            initSilk { ctx ->
                initSilkWidgets(ctx)
                initSilkWidgetsKobweb(ctx)
                ctx.theme.registerStyle("company-card", CompanyCardStyle)
                ctx.theme.registerStyle("service-card", ServiceCardStyle)
                ctx.theme.registerStyle("gw2-frame", Gw2FrameStyle)
                ctx.theme.registerStyle("gw2-brush-button", Gw2BrushButtonStyle)
                ctx.theme.registerStyle("gw2-secondary-button", Gw2SecondaryButtonStyle)
                ctx.theme.registerStyle("gw2-trait-node", Gw2TraitNodeStyle)
            }
            silkInitialized = true
        }
        root = document.createElement("div") as HTMLElement
        document.body?.appendChild(root)
    }

    @AfterTest
    fun teardown() {
        root.remove()
    }

    @Test
    fun sectionTitleRendersSemanticHeadingAndTitle() {
        val composition = renderComposable(root = root) {
            SectionTitle(section = Section.About)
        }
        try {
            val h2 = root.querySelector("h2")
            assertNotNull(h2, "SectionTitle should render an <h2> subtitle")
            assertEquals(Section.About.subtitle, h2.textContent)
            assertTrue(root.textContent?.contains(Section.About.title) == true)
        } finally {
            composition.dispose()
        }
    }

    @Test
    fun skillBarRendersTitleAndInitialZeroPercentWhenNotAnimated() {
        val composition = renderComposable(root = root) {
            SkillBar(
                title = "Resilience",
                index = 0,
                percentage = 90.percent,
                animated = false
            )
        }
        try {
            val text = root.textContent.orEmpty()
            assertTrue(text.contains("Resilience"))
            assertTrue(text.contains("0%"))
        } finally {
            composition.dispose()
        }
    }

    @Test
    fun serviceCardUsesClassInsteadOfDuplicateId() {
        val composition = renderComposable(root = root) {
            ServiceCard(service = Service.Android)
        }
        try {
            assertNull(root.querySelector("#iconBox"), "ServiceCard should not use #iconBox id")
            assertNotNull(root.querySelector(".service-icon-box"), "ServiceCard should use .service-icon-box class")
            val text = root.textContent.orEmpty()
            assertTrue(text.contains(Service.Android.title))
        } finally {
            composition.dispose()
        }
    }

    @Test
    fun companyCardRendersRoleAndAccessibleLogo() {
        val composition = renderComposable(root = root) {
            CompanyCard(company = Company.MercadoLibre)
        }
        try {
            val img = root.querySelector("img")
            assertNotNull(img, "CompanyCard should render an <img> logo")
            assertEquals("${Company.MercadoLibre.companyName} Logo", img.getAttribute("alt"))
            assertTrue(root.textContent?.contains(Company.MercadoLibre.role) == true)
        } finally {
            composition.dispose()
        }
    }
}
