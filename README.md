# Correctly

<p align="center">
  <img src="./assets/logo.svg" width="128" height="128" alt="Correctly Logo" />
</p>

A premium, developer-centric Android application that acts as a background text utility to check grammar and polish text in any host application. When you select text in any app, **Correctly** registers a custom menu item in the text selection context menu. When clicked, it queries your configured LLM (Gemini, Groq, or OpenRouter) and lets you replace the selected text or copy it to the clipboard inline.

Styled with a sleek, minimalist **Vercel-inspired design** supporting a dynamic OS-aware theme and a custom-drawn **Threads-inspired logo**.

---

## What is Correctly?
Correctly is a native Android tool designed to solve the friction of constant copy-pasting between chat apps, emails, and LLM interfaces to correct typos and grammar. By integrating with Android's system-level `PROCESS_TEXT` intents, it brings the power of advanced language models directly into your text selection menu, allowing one-click polishing without leaving your active app.

---

## Features

### Present Features (Implemented)
* **Custom Context Action**: Registered via Android `PROCESS_TEXT` intents to run inline across any edit text fields in other apps.
* **Vercel Monochrome Aesthetics**: Automatic light and dark mode adaptation that changes backgrounds, borders, and controls to absolute black and white styling.
* **Dynamic Threads-Style Logo**: A vector logo dynamically drawn on Compose Canvas (adapting stroke colors based on system theme) and scaled inside launcher icons for Android's maskable safe zone limits.
* **Responsive Dashboard**: Re-arranges controls into a split side-by-side layout on tablets (7" and 10" tabs) and single vertical stacks on phones.
* **OpenAI-Compatible Networking**: Unified client connecting to multiple LLM providers (Gemini, Groq, OpenRouter) with standard API JSON request formats.
* **Local Workspace Skill (`.agents/`)**: Includes a persistent `android-context-menu-actions` workspace skill so any agentic IDE or LLM working on the project has immediate domain context.

### Upcoming Features (Roadmap)
* **Custom Tone Presets**: Quick toggles to switch between styling modes (e.g., *Formal Indian English*, *Sleek Tech Pitch*, *Casual Slack DM*, *Academic Proofread*).
* **On-Device Offline LLM**: Support for lightweight local models (e.g., Gemini Nano or Ollama) for offline grammar correction.
* **Polishing History**: An optional local SQLite log of previous corrections, allowing users to restore or view past edits.
* **Batch Document Polish**: A dedicated dashboard feature to import and polish entire text files at once.

---

## Project Structure
```
Correctly/
├── .agents/                    # Agent customizations root
│   └── skills/
│       └── android-context-menu-actions/
│           └── SKILL.md        # Persistent workspace AI instructions
├── app/
│   ├── src/main/java/com/example/correctly/
│   │   ├── MainActivity.kt     # Dashboard Settings Screen
│   │   ├── ProcessTextActivity.kt # Translucent Dialog Overlay Activity
│   │   ├── LlmClient.kt        # OpenAI HTTP client layer
│   │   ├── SettingsManager.kt  # SharedPreferences storage wrapper
│   │   └── ThreadsLogo.kt      # Dynamic Compose Canvas logo drawing
│   └── src/main/res/
│       ├── drawable-v24/       # Scaled maskable icon foreground vectors
│       └── values/themes.xml   # Dialog styles
```

---
<center>Build using Antigravity-CLI</center>
