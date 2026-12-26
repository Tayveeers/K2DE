@file:Suppress("unused", "PackageName")
package org.K2DE

import javax.swing.*
import java.awt.*
import java.awt.event.*
import javax.sound.sampled.*
import java.io.File

fun createWindow(w: Int, h: Int, name: String): JFrame {
    val frame = JFrame(name)
    frame.setSize(w, h)
    frame.layout = null
    frame.defaultCloseOperation = JFrame.EXIT_ON_CLOSE
    frame.setLocationRelativeTo(null)
    frame.isVisible = true
    return frame
}
fun textField(x: Int, y: Int, w: Int, h:Int, text: String): JTextArea {
    val field = JTextArea(text)
    field.setBounds(x, y, w, h)
    field.isEditable = true
    field.lineWrap = true
    field.wrapStyleWord = true
    return field
}
fun textLabel(x: Int, y: Int, w: Int, h:Int, text: String): JTextArea {
    val field = JTextArea(text)
    field.setBounds(x, y, w, h)
    field.isEditable = false
    field.lineWrap = true
    field.wrapStyleWord = true
    return field
}
fun debug(frame: Container) {
    frame.revalidate()
    frame.repaint()
}
fun button(x: Int, y: Int, w: Int, h:Int, text: String): JButton {
    val btn = JButton(text)
    btn.setBounds(x, y, w, h)
    return btn
}
fun JComponent.console() {
    this.background = Color.BLACK
    this.foreground = Color.GREEN
    this.font = Font(Font.MONOSPACED, Font.PLAIN, 14)
}
fun JComponent.system() {
    this.background = Color.BLACK
    this.foreground = Color.WHITE
    this.font = Font(Font.DIALOG, Font.PLAIN, 14)
}
fun JFrame.black() {
    this.contentPane.background = Color.BLACK
}
fun JFrame.white() {
    this.contentPane.background = Color.WHITE
}
fun JButton.onClick(action: () -> Unit) {
    this.addActionListener { action() }
}
fun JFrame.close() {
    this.dispose()
}
fun timer(delay: Int, repeat: Boolean = false, action: () -> Unit): Timer {
    val t = Timer(delay) { action() }
    t.isRepeats = repeat
    t.start()
    return t
}
fun image(x: Int, y: Int, w: Int, h: Int, path: String): JLabel {
    val rawImage = ImageIcon(path)
    val scaledImage = rawImage.image.getScaledInstance(w, h, Image.SCALE_SMOOTH)
    val label = JLabel(ImageIcon(scaledImage))
    label.setBounds(x, y, w, h)
    return label
}
fun JFrame.keyAction(action: (String) -> Unit) {
    contentPane.addMouseListener(object : MouseAdapter() {
        override fun mousePressed(e: MouseEvent) { requestFocusInWindow() }
    })
    KeyboardFocusManager.getCurrentKeyboardFocusManager().addKeyEventDispatcher { e ->
        val focus = focusOwner
        val isTyping = focus is JTextArea && focus.isEditable
        if (isActive && !isTyping && e.id == KeyEvent.KEY_PRESSED) {
            action(KeyEvent.getKeyText(e.keyCode).uppercase())
        }
        false
    }
}
fun JComponent.moveBy(dx: Int, dy: Int) = setLocation(x + dx, y + dy)
fun JComponent.pos(x: Int, y: Int) = setLocation(x, y)
fun JComponent.resize(w:Int, h: Int) = setSize(w, h)
fun JComponent.delete() { val p = this.parent ?: return; p.remove(this); debug(p) }
fun JComponent.touches(other: JComponent): Boolean = bounds.intersects(other.bounds)
fun JLabel.onClick(action: () -> Unit) {
    addMouseListener(object : MouseAdapter() {
        override fun mouseClicked(e: MouseEvent?) {
            action()
        }
    })
}
fun JComponent.deleteIfOut() { val p = this.parent ?: return; if (x > p.width || y > p.height || x + width < 0 || y + height < 0) delete()}
fun playSound(path: String): Clip? {
    if (path.isBlank()) return null
    return try {
        val audioStream = AudioSystem.getAudioInputStream(File(path))
        val clip = AudioSystem.getClip()
        clip.open(audioStream)
        clip.addLineListener { event ->
            if (event.type == LineEvent.Type.STOP) clip.close()
        }
        clip.start()
        clip
    } catch (e: Exception) {
        println("K2DE Error: Could not play sound '$path'")
        null
    }
}
fun alert(message: String, title: String = "Info") {
    JOptionPane.showMessageDialog(null, message, title, JOptionPane.INFORMATION_MESSAGE)
}

fun ask(question: String, title: String = "Input"): String? {
    return JOptionPane.showInputDialog(null, question, title, JOptionPane.QUESTION_MESSAGE)
}
fun JLabel.changeImage(path: String) {
    val raw = ImageIcon(path).image
    icon = ImageIcon(raw.getScaledInstance(width, height, Image.SCALE_SMOOTH))
}
fun JComponent.bg(hex: String) { background = Color.decode(hex); isOpaque = true }
fun JComponent.fg(hex: String) { foreground = Color.decode(hex) }
fun JComponent.invisible() { isVisible = false }
fun JComponent.visible() { isVisible = true }
fun random(min: Int, max: Int): Int = (min..max).random()
