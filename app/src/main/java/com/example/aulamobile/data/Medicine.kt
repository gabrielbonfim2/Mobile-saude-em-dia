package com.example.aulamobile.data

import androidx.room.Entity
import androidx.room.PrimaryKey

// Tabela "medicines" do banco. userId separa os remédios de cada usuário.
// takenDate guarda o dia (yyyy-MM-dd) em que a dose foi marcada.
// Assim, a dose volta a ficar "pendente" automaticamente no dia seguinte.
@Entity(tableName = "medicines")
data class Medicine(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val userId: String,
    val name: String,
    val dosage: String,
    val time: String,
    val notes: String = "",
    val takenDate: String = ""
)
