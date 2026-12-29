# Aesthetics Wiki — Liquid Glass

A modern, Android-native **Aesthetics Wiki** encyclopedia and discovery app built with an Apple-inspired **Liquid Glass** UI and live integration with the [Aesthetics Wiki (Fandom)](https://aesthetics.fandom.com/wiki/Aesthetics_Wiki) API.

## ✨ Features

- **Liquid Glass UI** — Translucent frosted glass surfaces, soft specular highlights, floating pill bottom navigation bar, smooth spring transitions, and Dark / Light themes.
- **Live Aesthetics Wiki Integration** — Powered directly by the MediaWiki API (`action=query` & `action=parse`) with offline-first fallback.
- **Home Screen** — Featured aesthetic hero card with live photos, Random Aesthetic discovery, Trending carousel, Recently Explored history, and Browse Categories (`100+ styles · Live`).
- **Infinite Explore Feed** — Endless scroll across **All** aesthetics and every category (Nature, Academia, Internet, Dreamcore, Weirdcore, Retro, Cyber, Fashion, Minimalism, Vintage).
- **Live Search** — Instant search across curated entries plus up to **100 live Aesthetics Wiki results** with thumbnails and clickable `#mood` suggestion chips.
- **Ad-Free Editorial Reader** — Fetches pure article content via the MediaWiki Parse API and strips Fandom ads, popups, video players, and maintenance banners into a clean, modern reader with themed headers and in-app wiki link navigation.
- **Library & Moodboard** — Persistent offline bookmarks, recently viewed history, and an auto-curated shuffleable personal moodboard.
- **Smooth Mobile Controls** — Drag-down (or tap) bottom sheet handle to dismiss, tap-to-copy color palettes, share button, and Android hardware back-button support.
- **Custom AMOLED Background & Icon** — Minimal dark aesthetic background paired with a custom Android launcher icon.

## 📦 Download & Install

Grab the latest signed APK from the [Releases](https://github.com/sj9t/aesthetics-wiki-liquid-glass/releases) page (`AestheticsWiki-LiquidGlass.apk`) and install it on your Android device (Android 7.0+ / API 24+).

## 🛠 Architecture

- `index.html` — Complete Liquid Glass UI, offline curated dataset, safe storage layer, live MediaWiki API client, infinite scroll, and ad-free editorial reader.
- `android-apk/` — Lightweight native Android WebView wrapper (`MainActivity.java`, `AndroidManifest.xml`, launcher icons, and assets).

## 🙏 Attribution

Encyclopedia content, summaries, and live images are sourced from [Aesthetics Wiki (Fandom)](https://aesthetics.fandom.com/wiki/Aesthetics_Wiki). All entries attribute and link back to their original articles.
