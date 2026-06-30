# Contributing to Correctly

We welcome contributions from the developer community! Whether you are fixing a typo in the documentation, implementing a new LLM provider, or optimizing Compose layouts, here is how you can help.

---

## 1. Getting Started

### Prerequisites
To build and run the project locally, you will need:
* **Java Development Kit (JDK)** version 17 or higher.
* **Android SDK** version 37 (API level 37).
* **Android Emulator** or a physical device with USB Debugging enabled.

### Local Development Setup
1. Fork and clone the repository:
   ```bash
   git clone https://github.com/your-username/Correctly.git
   cd Correctly
   ```
2. Open the project in **Android Studio** or your preferred editor.
3. If you are using an agentic IDE or the Google Antigravity CLI, the local skill at [SKILL.md](file:///.agents/skills/android-context-menu-actions/SKILL.md) will be loaded automatically to assist you with development tasks.

---

## 2. Design Standards & Principles

To maintain a premium, clean user experience, please follow these guidelines when adding features:

* **Sleek Monochrome Aesthetics**: Align all layout changes with Vercel's signature styling. Use `MaterialTheme.colorScheme` instead of hardcoded hex values to support dynamic switching between pure black and pure white themes.
* **Dynamic Assets**: Always configure logos and graphics (using custom Compose Canvas paths or Vector Drawables) to adapt to the active theme. Ensure launcher icons sit comfortably within the **72dp circular safe zone** to support adaptive masking.
* **Responsive Grid Layouts**: When modifying dashboards, ensure columns rearrange responsively (e.g. side-by-side two-column dashboard on tablets/landscape screens, single column on phones) by checking `LocalConfiguration.current.screenWidthDp`.
* **Lightweight Network Layer**: Prefer using standard OkHttp post requests with `JSONObject` payloads over bulky multi-provider SDKs to keep the compiled APK footprint small.

---

## 3. How to Build & Test

Before opening a pull request, verify that your changes compile and build successfully:

```bash
# Clean the project and verify building
./gradlew clean assembleDebug
```

Alternatively, you can ask the Antigravity agent to run checks and verify:
```bash
agy --print "verify compilation of my local changes in Correctly"
```

---

## 4. Submitting a Pull Request

1. Create a descriptive branch for your changes:
   ```bash
   git checkout -b feature/your-feature-name
   ```
2. Commit your code using clean, descriptive commit messages.
3. Push your branch and open a **Pull Request** targeting the `main` branch.
4. Describe your changes clearly in the PR description, including screenshots of the updated UI in both Light and Dark themes if applicable.
