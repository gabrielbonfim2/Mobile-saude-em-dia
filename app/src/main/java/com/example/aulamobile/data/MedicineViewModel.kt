package com.example.aulamobile.data

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MedicineViewModel(application: Application) : AndroidViewModel(application) {
    private val userId = FirebaseAuth.getInstance().currentUser?.uid ?: "local"
    private val repository = MedicineRepository(application, userId)

    val medicines = repository.medicines.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5_000),
        emptyList()
    )

    init {
        viewModelScope.launch { repository.prepare() }
    }

    fun add(name: String, dosage: String, time: String, notes: String) {
        viewModelScope.launch {
            repository.insert(
                Medicine(userId = userId, name = name, dosage = dosage, time = time, notes = notes)
            )
        }
    }

    fun update(medicine: Medicine) {
        viewModelScope.launch { repository.update(medicine) }
    }

    fun delete(medicine: Medicine) {
        viewModelScope.launch { repository.delete(medicine) }
    }
}
