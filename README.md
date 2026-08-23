<div align="center">

# 🚀 Andres Diaz — Developer Portfolio

**A modern, responsive, high-performance personal portfolio built 100% in Kotlin using Kobweb & Compose HTML.**

[![Kotlin](https://img.shields.io/badge/Kotlin-2.1.10-7F52FF.svg?style=for-the-badge&logo=kotlin&logoColor=white)](https://kotlinlang.org/)
[![Compose Multiplatform](https://img.shields.io/badge/Compose_HTML-1.7.1-4285F4.svg?style=for-the-badge&logo=jetpackcompose&logoColor=white)](https://www.jetbrains.com/lp/compose-multiplatform/)
[![Kobweb](https://img.shields.io/badge/Kobweb-0.20.3-00A78E.svg?style=for-the-badge)](https://kobweb.varabyte.com/)
[![License](https://img.shields.io/badge/License-MIT-blue.svg?style=for-the-badge)](LICENSE)

[🌐 Live Demo](https://shmbles.github.io/andres-diaz/) · [💼 LinkedIn](https://www.linkedin.com/in/andres-diaz-mobile-dev/) · [🐙 GitHub](https://github.com/Shmbles)

</div>

---

## 📖 Overview

This project is a personal landing page and portfolio designed to showcase software engineering experience, core technical capabilities, and professional background. It serves as an interactive companion to my LinkedIn profile, demonstrating modern web development capabilities using the **Kotlin** ecosystem.

### ✨ Key Features

- 📱 **Fully Responsive Layout**: Seamless experience across Desktop, Tablet, and Mobile devices powered by Kobweb Silk Breakpoints.
- 🎨 **Modern Design System**: Clean typography, brand palette (Teal `#00A78E` & Deep Navy `#121D34`), and smooth CSS micro-interactions.
- 📊 **Animated Skill Indicators**: Staggered animated progress bars and counter increments that trigger dynamically when scrolled into the viewport.
- 🏢 **Featured Companies Showcase**: Highlighted experience with leading tech companies and startups (*MercadoLibre, Backbase, Bineo, Kastech, Pulppo*).
- 🍔 **Mobile Drawer Navigation**: Slide-out navigation menu for smaller screens with smooth overlay dismiss.
- ⬆️ **Scroll-to-Top Interaction**: Floating action button with scroll-depth detection and smooth page reset.

---

## 🛠️ Tech Stack & Architecture

| Layer | Technology |
|---|---|
| **Language** | [Kotlin Multiplatform (Kotlin/JS)](https://kotlinlang.org/) |
| **UI Framework** | [Compose HTML](https://github.com/JetBrains/compose-multiplatform) & [Silk UI](https://github.com/varabyte/kobweb) |
| **Web Engine** | [Kobweb](https://kobweb.varabyte.com/) |
| **Styling** | Kobweb `CssStyle`, CSS Modifiers, Responsive Breakpoints |
| **Icons** | Silk FontAwesome Icons (`silk-icons-fa`) |
| **Build System** | Gradle Version Catalogs (`libs.versions.toml`) |

### 📂 Project Structure

```text
andres-diaz/
├── site/
│   └── src/jsMain/
│       ├── kotlin/com/shmbles/web/
│       │   ├── AppEntry.kt            # Silk application root wrapper
│       │   ├── pages/
│       │   │   └── Index.kt           # Main landing page route
│       │   ├── sections/
│       │   │   ├── MainSection.kt      # Hero banner, avatar & CTA
│       │   │   ├── AboutSection.kt     # Bio & animated skill bars
│       │   │   ├── ServiceSection.kt   # Core technical capabilities
│       │   │   ├── CompaniesSection.kt # Companies & roles showcase
│       │   │   └── FooterSection.kt    # Social links & copyright
│       │   ├── components/            # Reusable UI widgets
│       │   │   ├── Header.kt          # Responsive navigation header
│       │   │   ├── OverflowMenu.kt    # Mobile navigation drawer
│       │   │   ├── CompanyCard.kt     # Company logo & role card
│       │   │   ├── ServiceCard.kt     # Skill & domain service card
│       │   │   ├── SkillBar.kt        # Animated progress bar
│       │   │   ├── SocialBar.kt       # Social links sidebar
│       │   │   └── BackToTopButton.kt # Floating scroll-to-top button
│       │   ├── models/                # Domain models & Theme tokens
│       │   ├── styles/                # CssStyle definitions & transitions
│       │   └── util/                  # Constants, Viewport observer & helpers
│       └── resources/public/          # Static assets (SVGs, images, fonts)
└── gradle/
    └── libs.versions.toml             # Centralized dependency catalog
```

---

## 🚀 Getting Started

### Prerequisites

- **JDK 17** or higher
- [Kobweb CLI](https://github.com/varabyte/kobweb#installation) (optional, but recommended)

### 💻 Local Development

1. **Clone the repository:**
   ```bash
   git clone https://github.com/Shmbles/andres-diaz.git
   cd andres-diaz
   ```

2. **Start the development server with live-reloading:**
   ```bash
   cd site
   kobweb run
   ```

3. **Open in your browser:**
   ```text
   http://localhost:8080
   ```

---

## 📦 Building & Exporting

To create an optimized, static production build for hosting on **GitHub Pages**, **Netlify**, or **Vercel**:

```bash
# Export static HTML/JS bundle
kobweb export

# Or build the client distribution via Gradle
./gradlew :site:jsBrowserDevelopmentExecutableDistribution
```

The exported site will be ready in `site/.kobweb/site`.

---

## 🧪 Testing (Unit + E2E with Maestro)

```bash
# Run Kotlin/JS unit & component tests
./gradlew :site:jsBrowserTest --no-daemon

# Run Maestro E2E tests against the static export (Desktop 1440x900 & Mobile 390x844)
./scripts/run-maestro-web.sh

# Run Maestro smoke test on a connected Android device/emulator in Chrome
./scripts/run-maestro-android.sh
```

---

## 📬 Contact & Links

- **LinkedIn**: [Andres Diaz](https://www.linkedin.com/in/andres-diaz-mobile-dev/)
- **GitHub**: [@Shmbles](https://github.com/Shmbles)

---

<div align="center">
  <sub>Built with ❤️ using Kotlin & Kobweb</sub>
</div>