package net.typho.aga_editor.window.editor.styling

import net.typho.compilation_util.java.lexer.*
import net.typho.compilation_util.java.java.parser.JpAnnotation
import net.typho.compilation_util.java.java.parser.JpField
import net.typho.compilation_util.java.java.parser.JpMethod
import net.typho.parsing_util.StringView
import java.text.AttributedCharacterIterator
import java.text.AttributedString

open class JavaCompilerStyling : Styling {
    @JvmField
    protected val lexer = _root_ide_package_.net.typho.compilation_util.java.lexer.JavaLexer()
    @JvmField
    protected val tokens = mutableListOf<net.typho.compilation_util.java.lexer.JlToken>()
    @JvmField
    protected var parsed: net.typho.compilation_util.java.parser.JpFile? = null

    override fun update(text: CharSequence, defaultAttributes: Map<AttributedCharacterIterator.Attribute, Any>): List<AttributedCharacterIterator> {
        tokens.clear()
        lexer.process(text, tokens)
        parsed = _root_ide_package_.net.typho.compilation_util.java.parser.JavaParser.parse(tokens)

        return buildList {
            var textStart = 0

            var parenthesesInc = 0
            var bracketsInc = 0
            var bracesInc = 0
            var angleBracketsInc = 0

            text.forEachIndexed { textEnd, ch ->
                if (ch == '\n') { // TODO
                    val view = StringView(text, textStart until textEnd)

                    if (view.isEmpty()) {
                        add(AttributedString("").iterator)
                    } else {
                        val attributed = AttributedString(view.toString(), defaultAttributes)

                        fun style(range: IntRange, styling: Map<AttributedCharacterIterator.Attribute, Any?>) {
                            // TODO optimize
                            val min = (range.first - textStart).coerceAtLeast(0)
                            val max = (range.last - textStart).coerceAtMost(view.length)

                            if ((max - min) > 0) {
                                attributed.addAttributes(
                                    styling,
                                    min,
                                    max
                                )
                            }
                        }

                        fun style(anno: JpAnnotation) {
                            anno.type.path.tokens.forEach { style(it.text.range, Styling.annotations) }
                        }

                        tokens.forEach { token ->
                            when (token) {
                                is JlComment -> Styling.comments
                                is JlError -> Styling.error
                                is JlKeyword -> Styling.keywords
                                is JlNumber -> Styling.numbers
                                is JlPunctuation -> when (token.char) {
                                    '(' -> Styling.brackets[(parenthesesInc++) % Styling.brackets.size]
                                    ')' -> Styling.brackets[((parenthesesInc - 1).coerceAtLeast(0).also { parenthesesInc = it }) % Styling.brackets.size]

                                    '[' -> Styling.brackets[(bracketsInc++) % Styling.brackets.size]
                                    ']' -> Styling.brackets[((bracketsInc - 1).coerceAtLeast(0).also { bracketsInc = it }) % Styling.brackets.size]

                                    '{' -> Styling.brackets[(bracesInc++) % Styling.brackets.size]
                                    '}' -> Styling.brackets[((bracesInc - 1).coerceAtLeast(0).also { bracesInc = it }) % Styling.brackets.size]

                                    '<' -> Styling.brackets[(angleBracketsInc++) % Styling.brackets.size]
                                    '>' -> Styling.brackets[((angleBracketsInc - 1).coerceAtLeast(0).also { angleBracketsInc = it }) % Styling.brackets.size]

                                    else -> null
                                }
                                is JlText -> Styling.strings
                                else -> null
                            }?.let { style(token.text.range, it) }
                        }

                        parsed?.let { parsed ->
                            for (cls in parsed.classes) {
                                cls.annotations.forEach { style(it) }

                                for (attribute in cls.attributes) {
                                    if (attribute is JpWithAnnotations) {
                                        attribute.annotations.forEach { style(it) }
                                    }

                                    when (attribute) {
                                        is JpField -> {
                                            style(
                                                attribute.name.text.range,
                                                if (attribute.access.any { it.type == JlKeywordType.STATIC }) Styling.staticProperty else Styling.instanceProperty
                                            )
                                        }
                                        is JpMethod -> {
                                            style(attribute.name.text.range, Styling.methodDef)
                                        }
                                    }
                                }
                            }
                        }

                        add(attributed.iterator)
                    }

                    textStart = textEnd + 1
                }
            }
        }
    }

    open class JavaTokenCharacterIterator(
        text: CharSequence,
        tokens: List<JlToken>,
        @JvmField
        val tokenOffset: Int,
        @JvmField
        val defaultAttributes: Map<AttributedCharacterIterator.Attribute, Any>
    ) : TokenCharacterIterator<JlToken>(text, tokens) {
        override val Jlrange: IntRange
            get() = (text.range.first + tokenOffset)..(text.range.last + tokenOffset)
        override val Jlattributes: Map<AttributedCharacterIterator.Attribute, Any>
            get() = when (this) {
                is JlComment -> Styling.comments
                is JlError -> Styling.error
                is JlIdentifier -> Styling.methodDef
                is JlKeyword -> Styling.keywords
                is JlNumber -> Styling.numbers
                is JlPunctuation -> Styling.brackets[0] // TODO
                is JlText -> Styling.strings
            }

        override fun clone() = JavaTokenCharacterIterator(text, tokens.toList(), tokenOffset, defaultAttributes.toMap())

        override fun toString(): String {
            return "JavaTokenCharacterIterator($text)"
        }
    }

    /*
    open fun style(token: LexerToken, document: StyledDocument) {
        val style = when (token) {
            is LexerToken.Comment -> Styling.comments
            is LexerToken.Error -> Styling.error
            is LexerToken.Identifier -> Styling.methodDef // TODO
            is LexerToken.Keyword -> Styling.keywords
            is LexerToken.Number -> Styling.numbers
            is LexerToken.Punctuation -> Styling.brackets[0]
            is LexerToken.Text -> Styling.strings
        }

        document.setCharacterAttributes(
            token.text.range.first,
            token.text.range.last - token.text.range.first,
            style,
            false
        )
    }

    override fun apply(file: Path, document: StyledDocument, change: DocumentEvent?): Runnable {
        val tokens = lexer.process(document.getText(0, document.length))

        return {
            val start = System.currentTimeMillis()
            document.setCharacterAttributes(0, document.length, Styling.clear, true)

            for (token in tokens) {
                style(token, document)
            }
            println("${System.currentTimeMillis() - start} ms apply")
        }
    }
     */
}