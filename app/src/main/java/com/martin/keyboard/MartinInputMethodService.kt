package com.martin.keyboard

import android.inputmethodservice.InputMethodService
import android.view.View

class MartinInputMethodService : InputMethodService() {
    override fun onCreateInputView(): View {
        return MartinKeyboardView(this) { value ->
            val ic = currentInputConnection ?: return@MartinKeyboardView
            when (value) {
                "⌫" -> ic.deleteSurroundingText(1, 0)
                "↵" -> ic.commitText("\n", 1)
                "⇧", "123", "☺", "🌐" -> { /* mode/tool controls added in next iteration */ }
                "space" -> ic.commitText(" ", 1)
                else -> ic.commitText(value, 1)
            }
        }
    }
}
