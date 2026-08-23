package com.shmbles.web

import com.shmbles.web.models.Company
import com.shmbles.web.models.ImpactMetric
import com.shmbles.web.models.Language
import com.shmbles.web.models.Project
import com.shmbles.web.models.Section
import com.shmbles.web.models.Service
import com.shmbles.web.models.Skill
import com.shmbles.web.util.Constants
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotEquals
import kotlin.test.assertTrue

class ModelsTest {

    @Test
    fun sectionsHaveUniqueIdsAndMatchingAnchorPaths() {
        val ids = Section.entries.map { it.id }
        assertEquals(ids.size, ids.distinct().size, "Section IDs must be unique")
        Section.entries.forEach { section ->
            assertTrue(section.id.isNotBlank(), "Section id must not be blank")
            assertTrue(section.title.isNotBlank(), "Section title must not be blank")
            assertTrue(section.titleEs.isNotBlank(), "Section Spanish title must not be blank")
            assertEquals("#${section.id}", section.path, "Section path must match #id")
        }
    }

    @Test
    fun companiesHaveValidNamesRolesAndOptimizedLogos() {
        assertTrue(Company.entries.isNotEmpty())
        Company.entries.forEach { company ->
            assertTrue(company.companyName.isNotBlank(), "Company name must not be blank")
            assertTrue(company.role.isNotBlank(), "Company role must not be blank")
            assertTrue(company.roleEs.isNotBlank(), "Company Spanish role must not be blank")
            assertTrue(company.summary.isNotBlank(), "Company summary must not be blank")
            assertTrue(company.summaryEs.isNotBlank(), "Company Spanish summary must not be blank")
            assertTrue(
                company.logo.endsWith(".webp") || company.logo.endsWith(".svg"),
                "Company logo ${company.logo} should be .webp or .svg"
            )
        }
        assertEquals(1, Company.entries.count { it.isCurrent }, "Exactly one current company should be marked")
    }

    @Test
    fun servicesHaveValidTitlesDescriptionsAndSvgIcons() {
        assertTrue(Service.entries.isNotEmpty())
        Service.entries.forEach { service ->
            assertTrue(service.title.isNotBlank(), "Service title must not be blank")
            assertTrue(service.titleEs.isNotBlank(), "Service Spanish title must not be blank")
            assertTrue(service.shortTitle.isNotBlank(), "Service shortTitle must not be blank")
            assertTrue(service.tier.isNotBlank(), "Service tier must not be blank")
            assertTrue(service.traitBonus.isNotBlank(), "Service traitBonus must not be blank")
            assertTrue(service.description.isNotBlank(), "Service description must not be blank")
            assertTrue(service.descriptionEs.isNotBlank(), "Service Spanish description must not be blank")
            assertTrue(service.imageDesc.isNotBlank(), "Service imageDesc must not be blank")
            assertTrue(service.icon.endsWith(".svg"), "Service icon ${service.icon} should be .svg")
        }
    }

    @Test
    fun skillsHaveValidPercentages() {
        assertTrue(Skill.entries.isNotEmpty())
        Skill.entries.forEach { skill ->
            assertTrue(skill.title.isNotBlank(), "Skill title must not be blank")
            assertTrue(skill.titleEs.isNotBlank(), "Skill Spanish title must not be blank")
            val pct = skill.percentage.value.toInt()
            assertTrue(pct in 1..100, "Skill percentage $pct must be between 1 and 100")
        }
    }

    @Test
    fun projectsHaveValidGithubLinksAndTags() {
        assertTrue(Project.entries.isNotEmpty())
        Project.entries.forEach { project ->
            assertTrue(project.title.isNotBlank(), "Project title must not be blank")
            assertTrue(project.url.startsWith("https://github.com/"), "Project URL must point to GitHub")
            assertTrue(project.tags.isNotEmpty(), "Project tags must not be empty")
            assertTrue(project.description.isNotBlank())
            assertTrue(project.descriptionEs.isNotBlank())
            assertNotEquals(project.description, project.descriptionEs)
        }
    }

    @Test
    fun localizationSwitchesBetweenEnglishAndSpanish() {
        assertEquals("Traits", Section.Service.localizedTitle(Language.EN))
        assertEquals("Talentos", Section.Service.localizedTitle(Language.ES))
        assertEquals("Armory", Section.Armory.localizedTitle(Language.EN))
        assertEquals("Armería", Section.Armory.localizedTitle(Language.ES))
        assertEquals("Software Engineer", Company.MercadoLibre.localizedRole(Language.EN))
        assertEquals("Ingeniero de Software", Company.MercadoLibre.localizedRole(Language.ES))
        assertEquals("cv_en.pdf", Constants.cvPdf(Language.EN))
        assertEquals("cv_es.pdf", Constants.cvPdf(Language.ES))
    }

    @Test
    fun impactMetricsHaveValidValuesAndTranslations() {
        assertEquals(4, ImpactMetric.entries.size)
        ImpactMetric.entries.forEach { metric ->
            assertTrue(metric.value.isNotBlank())
            assertTrue(metric.localizedLabel(Language.EN).isNotBlank())
            assertTrue(metric.localizedLabel(Language.ES).isNotBlank())
            assertTrue(metric.localizedDetail(Language.EN).isNotBlank())
            assertTrue(metric.localizedDetail(Language.ES).isNotBlank())
        }
    }

    @Test
    fun externalLinksUseHttps() {
        assertTrue(Constants.GITHUB_PROJECTS.startsWith("https://"))
        assertTrue(Constants.LINKEDIN.startsWith("https://"))
        assertTrue(Constants.EMAIL.contains("@"))
    }
}
