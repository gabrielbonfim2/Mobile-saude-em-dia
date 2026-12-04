package com.example.aulamobile.data

import android.content.Context
import org.json.JSONArray

class MedicineRepository(context: Context, private val userId: String) {
    private val dao = AppDatabase.get(context).medicineDao()
    private val prefs = context.getSharedPreferences("saude_em_dia", Context.MODE_PRIVATE)

    val medicines = dao.observeAll(userId)

    suspend fun insert(medicine: Medicine) = dao.insert(medicine)
    suspend fun update(medicine: Medicine) = dao.update(medicine)
    suspend fun delete(medicine: Medicine) = dao.delete(medicine)

    // Roda uma vez por usuário: traz para o banco o que estava salvo no SharedPreferences.
    // Se não houver nada salvo, cadastra os exemplos (como o app já fazia).
    suspend fun prepare() {
        val doneKey = "room_ready_$userId"
        if (prefs.getBoolean(doneKey, false)) return

        val raw = prefs.getString("meds_$userId", null)
        val initial = if (raw == null) {
            sampleMedicines(userId)
        } else {
            // Se a leitura falhar, não apaga nada e tenta de novo na próxima vez
            runCatching { readOld(raw) }.getOrNull() ?: return
        }
        dao.insertAll(initial)
        // Os dados antigos continuam no aparelho, como cópia de segurança
        prefs.edit().putBoolean(doneKey, true).apply()
    }

    private fun readOld(raw: String): List<Medicine> {
        val arr = JSONArray(raw)
        return (0 until arr.length()).map { i ->
            val o = arr.getJSONObject(i)
            Medicine(
                userId = userId,
                name = o.getString("name"),
                dosage = o.getString("dosage"),
                time = o.getString("time"),
                notes = o.optString("notes", ""),
                takenDate = o.optString("takenDate", "")
            )
        }
    }
}

private fun sampleMedicines(userId: String): List<Medicine> = listOf(
    Medicine(0, userId, "Vitamina C", "1 comprimido", "08:00", "Após o café da manhã"),
    Medicine(0, userId, "Medicamento prescrito", "Conforme receita", "14:00", "Exemplo demonstrativo"),
    Medicine(0, userId, "Vitamina D", "1 cápsula", "20:00", "Após o jantar")
)
