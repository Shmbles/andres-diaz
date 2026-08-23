package com.shmbles.web.models

enum class Section(
    val id: String,
    val title: String,
    val subtitle: String,
    val path: String,
    val titleEs: String,
    val subtitleEs: String
) {
    Home(id = "home", title = "Hero", subtitle = "", path = "#home", titleEs = "Héroe", subtitleEs = ""),
    About(id = "about", title = "Attributes", subtitle = "Why Hire Me?", path = "#about", titleEs = "Atributos", subtitleEs = "¿Por Qué Elegirme?"),
    Service(id = "service", title = "Traits", subtitle = "Elite Specializations", path = "#service", titleEs = "Talentos", subtitleEs = "Especializaciones Élite"),
    Armory(id = "armory", title = "Armory", subtitle = "Featured Quests", path = "#armory", titleEs = "Armería", subtitleEs = "Misiones Destacadas"),
    Companies(id = "companies", title = "Guilds", subtitle = "Guild History", path = "#companies", titleEs = "Gremios", subtitleEs = "Historial de Gremios");

    fun localizedTitle(lang: Language): String = if (lang == Language.ES) titleEs else title
    fun localizedSubtitle(lang: Language): String = if (lang == Language.ES) subtitleEs else subtitle
}
