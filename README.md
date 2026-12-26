# K2DE (Kotlin 2D Engine) v1.1

A lightweight, fast, and minimalist 2D engine and UI framework for Kotlin, built as a clean wrapper (facade) over standard Java libraries (`java.awt` and `javax.swing`).

It lets you create windows, apply themes, add buttons, images, timers, and global keyboard controls in just **10 lines of clean code**—without verbose Swing boilerplate and without losing access to native Swing methods.

---

## ⚠️ Requirements
* **JDK with Desktop Graphics Support (`java.desktop`):** Your JDK distribution must include the standard **`java.awt`** and **`javax.swing`** packages (any standard Desktop JDK such as Oracle JDK, OpenJDK, Liberica Full JDK, or Amazon Corretto works out of the box).
* **Architecture:** `K2DE` is a lightweight wrapper (aliases and extension functions) built on top of `javax.swing` and `java.awt`. All elements return native Swing objects (`JFrame`, `JButton`, `JTextArea`, `JLabel`), allowing you to freely mix engine shortcuts with standard Java Swing methods.

---

## 🚀 Quick Start (10 Lines of Code)

```kotlin
import org.K2DE.*

fun main() {
    val window = createWindow(800, 600, "It's working!")
    window.black()

    val text = textField(30, 30, 200, 30, "K2DE works!")
    text.console()

    window.add(text)
    debug(window)
}
```

---

## 📦 Installation (`K2DE_1.1.jar`)
1. Download **`K2DE_1.1.jar`** from the [Releases](../../releases) section.
2. Place the file into your project folder (e.g., `libs/`).
3. In **IntelliJ IDEA**, right-click `K2DE_1.1.jar` -> **Add as Library...** -> **OK**.
4. Import the library at the top of your Kotlin file:
   ```kotlin
   import org.K2DE.*
   ```

---

## 🛠 API Documentation (v1.1)

### 1. Window Management
* `createWindow(w, h, name)` — creates a centered window of size `w × h` with absolute positioning (`layout = null`) and exit-on-close behavior.
* `window.black()` / `window.white()` — quickly sets the window background color to black or white.
* `debug(window)` — forces the window to revalidate and repaint (recommended to call at the end of UI setup).
* `window.close()` — closes the window and frees resources.

### 2. Widgets & Graphics
All elements follow a unified `(x, y, w, h, ...)` signature:
* `textField(x, y, w, h, text)` — editable text input field.
* `textLabel(x, y, w, h, text)` — read-only text field.
* `button(x, y, w, h, text)` — clickable button.
* `image(x, y, w, h, path)` — loads an image (`.png`, `.jpg`, `.gif`) and automatically scales it to `w × h`.

### 3. Quick Styles
Apply built-in themes to any button or text field using dot notation:
* `element.console()` — retro terminal theme (black background, green text, `MONOSPACED` font).
* `element.system()` — dark system theme (black background, white text, `DIALOG` font with symbol support).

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

> **Note:** We also have a basic collision check function (`component.touches(other)`), though it is still raw/experimental and will be improved in future updates.

---

## 📄 License
This project is licensed under the **MIT License** — feel free to use and modify it in your projects with attribution.
