# K2DE (Kotlin 2D Engine)

A lightweight, minimalist 2D engine and UI wrapper for Kotlin built on top of standard Java Swing (`javax.swing`) and AWT (`java.awt`). Create windows, interfaces, and simple 2D games in just a few lines of code without boilerplate.

## 📦 Installation

### Option 1: Gradle (via JitPack)
Add JitPack to your `repositories` and K2DE to your `dependencies` in `build.gradle.kts`:

```kotlin
repositories {
    mavenCentral()
    maven("https://jitpack.io")
}

dependencies {
    implementation("com.github.Tayveeers:K2DE:v1.2")
}
```

### Option 2: Manual `.jar` (IntelliJ IDEA / Any Build System)
1. Download `K2DE_v1.2.jar` from the [Releases](https://github.com/Tayveeers/K2DE/releases) page.
2. Add it to your project libraries (`File -> Project Structure -> Libraries -> + -> Java`).
3. Import the library in your Kotlin file: `import org.K2DE.*`

> **Requirements:** Any standard desktop JDK with `java.desktop` support (Oracle JDK, OpenJDK, Liberica Full JDK, Amazon Corretto, etc.).

---

## 🚀 Quick Example

```kotlin
import org.K2DE.*

fun main() {
    val window = createWindow(800, 600, "K2DE Demo")
    window.black()

    val label = textLabel(30, 30, 250, 30, "K2DE v1.2 works!")
    label.console()
    window.add(label)

    val btn = button(30, 80, 150, 40, "Click me")
    btn.system()
    btn.onClick {
        alert("Hello from K2DE!")
    }
    window.add(btn)

    debug(window)
}
```

---

## 📖 Documentation

### 1. Window Management
* `createWindow(w, h, name)` — creates a centered window of size `w x h` with absolute positioning (`layout = null`) and exit-on-close behavior.
* `window.black()` / `window.white()` — quickly sets the window background color to black or white.
* `debug(window)` — forces the window to revalidate and repaint (recommended to call at the end of UI setup).
* `window.close()` — closes the window and frees resources.

### 2. Widgets & Graphics
All elements follow a unified `(x, y, w, h, ...)` signature:
* `textField(x, y, w, h, text)` — editable text input field.
* `textLabel(x, y, w, h, text)` — read-only text field.
* `button(x, y, w, h, text)` — clickable button.
* `image(x, y, w, h, path)` — loads an image (`.png`, `.jpg`, `.gif`) and automatically scales it to `w x h`.
* `image.changeImage(path)` — replaces the sprite/image on an existing `JLabel` on the fly without recreating the object.

### 3. Quick Styles & Visibility
Apply built-in themes, custom hex colors, or toggle visibility using dot notation:
* `element.console()` — retro terminal theme (black background, green text, `MONOSPACED` font).
* `element.system()` — dark system theme (black background, white text, `DIALOG` font with symbol support).
* `component.bg(hex)` — sets the background color using a hex string (e.g., `"#FF5500"`).
* `component.fg(hex)` — sets the text/foreground color using a hex string (e.g., `"#FFFFFF"`).
* `component.invisible()` / `component.visible()` — hides or shows any component on the screen.

### 4. Events, Timers & Keyboard
* `button.onClick { ... }` — concise click listener for buttons.
* `image.onClick { ... }` — concise click listener for images (`JLabel`).
* `timer(delayMs, repeat = false) { ... }` — Swing timer in milliseconds (runs once by default; pass `true` to loop).
* `window.keyAction { key -> ... }` — smart global keyboard listener (returns uppercase key names such as `"W"`, `"R"`, `"SPACE"`). Automatically pauses when typing inside an editable `textField` and restores focus when clicking on empty window space.

### 5. Delete, Move & Resize
Control positions, sizes, and object lifecycle for any component (`JComponent`):
* `component.pos(x, y)` — moves the component to exact `(x, y)` coordinates.
* `component.moveBy(dx, dy)` — shifts the component relatively by `(dx, dy)` pixels from its current position.
* `component.resize(w, h)` — changes the component's width and height on the fly.
* `component.delete()` — removes the component from the window and updates the screen.
* `component.deleteIfOut()` — automatically deletes the component if it goes outside the window bounds.
* `component.touches(other)` — checks rectangular bounding-box collision between two components (returns `true` if their bounds overlap).

### 6. Sound, Dialogs & Utilities
* `playSound(path)` — plays a `.wav` audio file in one line and automatically closes the audio stream when finished (returns `Clip?`).
* `alert(message, title = "Info")` — shows a simple popup message dialog.
* `ask(question, title = "Input")` — shows a popup text input dialog and returns the entered `String?`.
* `random(min, max)` — returns a random integer between `min` and `max` (inclusive).

---

## 📄 License
This project is licensed under the **MIT License** — feel free to use and modify it in your projects with attribution.
