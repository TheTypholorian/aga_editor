package net.typho.aga_editor.window.editor

import net.typho.gui_util.text.Font
import net.typho.gui_util.text.editor.StringTextEditorStorage

open class JavaTextEditorStorage(
    font: Font,
    text: String
) : StringTextEditorStorage(font, text) {
    override var text: String
        get() = super.text
        set(value) {
            super.text = value
            // TODO invalidate
        }
}