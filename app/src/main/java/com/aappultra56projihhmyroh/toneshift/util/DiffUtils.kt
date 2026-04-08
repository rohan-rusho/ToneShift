package com.aappultra56projihhmyroh.toneshift.util

import android.graphics.Color
import android.text.Spannable
import android.text.SpannableString
import android.text.style.BackgroundColorSpan
import android.text.style.ForegroundColorSpan

object DiffUtils {
    fun getHighlightedDiff(original: String, rewritten: String): SpannableString {
        val originalWords = original.split(" ")
        val rewrittenWords = rewritten.split(" ")
        val spannable = SpannableString(rewritten)

        var currentPos = 0
        for (word in rewrittenWords) {
            val startIndex = rewritten.indexOf(word, currentPos)
            if (startIndex == -1) continue
            
            val endIndex = startIndex + word.length
            
            if (!originalWords.contains(word)) {
                // Word is new/changed
                spannable.setSpan(
                    BackgroundColorSpan(Color.parseColor("#3300FF00")), // Light green background
                    startIndex,
                    endIndex,
                    Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
                )
                spannable.setSpan(
                    ForegroundColorSpan(Color.parseColor("#006400")), // Dark green text
                    startIndex,
                    endIndex,
                    Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
                )
            }
            currentPos = endIndex
        }
        return spannable
    }
}
