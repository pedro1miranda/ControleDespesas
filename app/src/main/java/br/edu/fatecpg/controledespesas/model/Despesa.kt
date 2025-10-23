package br.edu.fatecpg.controledespesas.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Despesa(
    @PrimaryKey(autoGenerate = true) val uid:Int,
    @ColumnInfo(name = "nm_descricao") val desc:String?,
    @ColumnInfo(name = "qt_valor") val valor:Float?,
    @ColumnInfo(name = "nm_categoria") val cat:String?,
    @ColumnInfo(name = "dt_data") val data:String?

)