package com.aappultra56projihhmyroh.toneshift.ui.main

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aappultra56projihhmyroh.toneshift.data.repository.ToneRepository
import com.aappultra56projihhmyroh.toneshift.domain.model.RewriteResult
import kotlinx.coroutines.launch

class MainViewModel(private val repository: ToneRepository) : ViewModel() {

    private val _inputText = MutableLiveData("")
    val inputText: LiveData<String> = _inputText

    private val _selectedTones = MutableLiveData<List<String>>(emptyList())
    val selectedTones: LiveData<List<String>> = _selectedTones

    private val _intensity = MutableLiveData("Balanced")
    val intensity: LiveData<String> = _intensity

    private val _isLoading = MutableLiveData(false)
    val isLoading: LiveData<Boolean> = _isLoading

    private val _rewriteResults = MutableLiveData<List<RewriteResult>>()
    val rewriteResults: LiveData<List<RewriteResult>> = _rewriteResults

    private val _vocabularySpectrum = MutableLiveData<Int>(0) // 0 to 100
    val vocabularySpectrum: LiveData<Int> = _vocabularySpectrum

    private val _quickTip = MutableLiveData<String>("Use active voice to sound more authoritative.")
    val quickTip: LiveData<String> = _quickTip

    fun setInputText(text: String) {
        _inputText.value = text
        analyzeVocabulary(text)
    }

    private fun analyzeVocabulary(text: String) {
        if (text.isBlank()) {
            _vocabularySpectrum.value = 0
            return
        }
        val words = text.split(Regex("\\s+")).filter { it.isNotBlank() }
        if (words.isEmpty()) {
            _vocabularySpectrum.value = 0
            return
        }
        
        val uniqueWords = words.map { it.lowercase() }.distinct().size
        val averageLength = words.map { it.length }.average()
        
        // Simple heuristic for "sophistication"
        // 0-30: Common, 31-70: Nuanced, 71-100: Sophisticated
        var score = (uniqueWords.toDouble() / words.size * 50) + (averageLength * 5)
        _vocabularySpectrum.value = score.toInt().coerceIn(0, 100)
        
        updateQuickTip(text)
    }

    private fun updateQuickTip(text: String) {
        val tips = listOf(
            "Use active voice to sound more authoritative.",
            "Shorter sentences often increase clarity.",
            "Avoid overusing adverbs for a stronger impact.",
            "Try incorporating more sensory language.",
            "Vary your sentence structure to keep readers engaged."
        )
        
        // Simple logic to change tip based on text length or just cycle
        val index = (text.length / 50) % tips.size
        _quickTip.value = tips[index]
    }

    fun applyAutoFix() {
        val currentText = _inputText.value ?: return
        // Mock auto-fix: simple capitalization and period
        if (currentText.isBlank()) return
        
        var fixed = currentText.trim()
        if (fixed.isNotEmpty() && !fixed[0].isUpperCase()) {
            fixed = fixed.replaceFirstChar { it.uppercase() }
        }
        if (fixed.isNotEmpty() && !fixed.endsWith(".")) {
            fixed += "."
        }
        _inputText.value = fixed
    }

    fun toggleTone(tone: String) {
        val current = _selectedTones.value ?: emptyList()
        if (current.contains(tone)) {
            _selectedTones.value = current.filter { it != tone }
        } else {
            _selectedTones.value = current + tone
        }
    }

    fun setIntensity(intensity: String) {
        _intensity.value = intensity
    }

    fun toggleFavorite(result: RewriteResult) {
        viewModelScope.launch {
            repository.toggleFavorite(result)
        }
    }

    fun generateRewrite() {
        val text = _inputText.value ?: return
        val tones = _selectedTones.value ?: return
        val intensityValue = _intensity.value ?: "Balanced"

        if (text.isBlank() || tones.isEmpty()) return

        viewModelScope.launch {
            _isLoading.value = true
            try {
                val results = repository.rewriteText(text, tones, intensityValue)
                _rewriteResults.value = results
            } catch (e: Exception) {
                // Handle error
            } finally {
                _isLoading.value = false
            }
        }
    }
}
