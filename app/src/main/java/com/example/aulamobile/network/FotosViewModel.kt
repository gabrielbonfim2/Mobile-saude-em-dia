package com.example.aulamobile.network

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

// Os três estados possíveis da tela
sealed interface FotosState {
    data object Loading : FotosState
    data object Error : FotosState
    data class Success(val photos: List<MarsPhoto>) : FotosState
}

class FotosViewModel : ViewModel() {
    var state: FotosState by mutableStateOf(FotosState.Loading)
        private set

    init {
        load()
    }

    fun load() {
        state = FotosState.Loading
        viewModelScope.launch {
            state = try {
                FotosState.Success(MarsApi.service.getPhotos())
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                FotosState.Error
            }
        }
    }
}
