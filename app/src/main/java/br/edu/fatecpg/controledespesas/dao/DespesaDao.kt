package br.edu.fatecpg.controledespesas.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import br.edu.fatecpg.controledespesas.model.Despesa

@Dao
interface DespesaDao {
    @Query("SELECT * FROM Despesa")
    fun getAll():List<Despesa>
}