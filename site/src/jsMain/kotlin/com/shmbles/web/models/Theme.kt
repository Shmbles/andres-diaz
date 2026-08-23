package com.shmbles.web.models

import org.jetbrains.compose.web.css.CSSColorValue
import org.jetbrains.compose.web.css.rgb

enum class Theme(val hex: String, val rgb: CSSColorValue) {
    Background(hex = "#0F1115", rgb = rgb(r = 15, g = 17, b = 21)),
    ObsidianTrack(hex = "#0A0C10", rgb = rgb(r = 10, g = 12, b = 16)),
    Surface(hex = "#161920", rgb = rgb(r = 22, g = 25, b = 32)),
    SurfaceElevated(hex = "#1D222B", rgb = rgb(r = 29, g = 34, b = 43)),
    Primary(hex = "#00A78E", rgb = rgb(r = 0, g = 167, b = 142)),
    PrimaryGlow(hex = "#4DE4CB", rgb = rgb(r = 77, g = 228, b = 203)),
    Gold(hex = "#C8A258", rgb = rgb(r = 200, g = 162, b = 88)),
    GoldSoft(hex = "#E7D6AF", rgb = rgb(r = 231, g = 214, b = 175)),
    Crimson(hex = "#B8292F", rgb = rgb(r = 184, g = 41, b = 47)),
    Secondary(hex = "#F2EDE2", rgb = rgb(r = 242, g = 237, b = 226)),
    Muted(hex = "#9DA4B0", rgb = rgb(r = 157, g = 164, b = 176)),
    BorderDark(hex = "#2A303C", rgb = rgb(r = 42, g = 48, b = 60))
}
