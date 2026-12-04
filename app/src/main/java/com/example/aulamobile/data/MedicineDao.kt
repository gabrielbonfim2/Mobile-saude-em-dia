package com.example.aulamobile.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

// Operações no banco: listar, cadastrar, editar e excluir
@Dao
interface MedicineDao {
    @Query("SELECT * FROM medicines WHERE userId = :userId ORDER BY time")
    fun observeAll(userId: String): Flow<List<Medicine>>

    @Insert
    suspend fun insert(medicine: Medicine)

    @Insert
    suspend fun insertAll(medicines: List<Medicine>)

    @Update
    suspend fun update(medicine: Medicine)

    @Delete
    suspend fun delete(medicine: Medicine)
}
