package com.aappultra56projihhmyroh.toneshift.ui.history

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.aappultra56projihhmyroh.toneshift.data.repository.ToneRepository
import com.aappultra56projihhmyroh.toneshift.domain.model.RewriteResult
import kotlinx.coroutines.launch

class HistoryViewModel(private val repository: ToneRepository) : ViewModel() {

    val history: LiveData<List<RewriteResult>> = repository.getHistory().asLiveData()

    fun toggleFavorite(result: RewriteResult) {
        viewModelScope.launch {
            repository.toggleFavorite(result)
        }
    }

    fun deleteRewrite(result: RewriteResult) {
        viewModelScope.launch {
            repository.deleteRewrite(result)
        }
    }

    fun clearHistory() {
        viewModelScope.launch {
            repository.clearHistory()
        }
    }
}
