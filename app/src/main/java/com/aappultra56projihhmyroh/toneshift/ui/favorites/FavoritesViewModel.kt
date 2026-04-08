package com.aappultra56projihhmyroh.toneshift.ui.favorites

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.aappultra56projihhmyroh.toneshift.data.repository.ToneRepository
import com.aappultra56projihhmyroh.toneshift.domain.model.RewriteResult
import kotlinx.coroutines.launch

class FavoritesViewModel(private val repository: ToneRepository) : ViewModel() {

    val favorites: LiveData<List<RewriteResult>> = repository.getFavorites().asLiveData()

    fun toggleFavorite(result: RewriteResult) {
        viewModelScope.launch {
            repository.toggleFavorite(result)
        }
    }
}
