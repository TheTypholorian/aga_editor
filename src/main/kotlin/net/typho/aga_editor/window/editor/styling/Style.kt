package net.typho.aga_editor.window.editor.styling

import net.typho.gui_util.text.FontStyles
import net.typho.standard_util.gui.Color

data class Style(
    @JvmField
    val color: Color,
    @JvmField
    val style: String = FontStyles.REGULAR,
    @JvmField
    val underline: Boolean = false, // TODO
) {
    companion object {
        @JvmField
        val keywords = Style(color = Color.Cached(0xE28C4F))
        @JvmField
        val comments = Style(color = Color.Cached(0x9BA2B2))
        @JvmField
        val numbers = Style(color = Color.Cached(0x55B7C6))
        @JvmField
        val strings = Style(color = Color.Cached(0x6DAA5C))
        @JvmField
        val annotations = Style(color = Color.Cached(0xD6BC60))
        @JvmField
        val methodDef = Style(color = Color.Cached(0x58A6F4))
        @JvmField
        val instanceProperty = Style(color = Color.Cached(0xCF8EE5))
        @JvmField
        val staticProperty = Style(color = Color.Cached(0xCF8EE5), style = FontStyles.ITALIC)
        @JvmField
        val error = Style(color = Color.Cached(0xE23431), underline = true)
        @JvmField
        val brackets = mutableListOf(
            Style(color = Color.Cached(0xFFDA60)),
            Style(color = Color.Cached(0x7BD856)),
            Style(color = Color.Cached(0x5F8FE2)),
            Style(color = Color.Cached(0x726EE5))
        )
    }
}