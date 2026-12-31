package net.typho.aga_editor

import net.typho.aga_editor.window.editor.JavaTextEditor
import net.typho.gui_util.resources.ResourceLoader
import net.typho.gui_util.tree.GuiTextEditor
import net.typho.gui_util.tree.GuiWindow
import net.typho.rendering_util.glfw.GlfwInit
import net.typho.standard_util.gui.GuiRect
import net.typho.standard_util.gui.GuiSize
import org.lwjgl.glfw.GLFW.glfwSwapInterval
import org.lwjgl.opengl.GL11.GL_BLEND
import org.lwjgl.opengl.GL11.GL_ONE_MINUS_SRC_ALPHA
import org.lwjgl.opengl.GL11.GL_SRC_ALPHA
import org.lwjgl.opengl.GL11.glBlendFunc
import org.lwjgl.opengl.GL11.glEnable
import kotlin.io.path.Path
import kotlin.io.path.absolute
import kotlin.io.path.readText

fun String.normalizeLineSeparators(): String {
    if (!contains('\r')) {
        return this
    }

    return lineSequence().joinToString(separator = "\n")
}

object AgaEditor {
    @JvmField
    val window = GuiWindow(GuiSize.Impl(1280, 800), "Aga Editor", ResourceLoader.FromClassLoader(Thread.currentThread().contextClassLoader))

    @JvmStatic
    fun main(args: Array<String>) {
        val sandbox = Path("sandbox").absolute()
        val testFile = sandbox.parent.parent.resolve("compilation_util").resolve("tests").resolve("JavaTest.java")

        window.children.add(
            JavaTextEditor(
                window.theme.getFont(window.guiContext),
                testFile.readText().normalizeLineSeparators()
            ).also {
                it.bounds = GuiRect.Size(5000, 5000)
            }
        )

        // TODO
        glEnable(GL_BLEND)
        glBlendFunc(GL_SRC_ALPHA, GL_ONE_MINUS_SRC_ALPHA)
        glfwSwapInterval(1)

        while (!window.shouldClose()) {
            window.update()
        }

        window.close()
        GlfwInit.close()
    }
}