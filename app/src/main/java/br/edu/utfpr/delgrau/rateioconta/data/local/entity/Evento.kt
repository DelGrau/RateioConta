package br.edu.utfpr.delgrau.rateioconta.data.local.entity

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(tableName = "eventos")
data class Evento(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    @ColumnInfo(name = "data_hora")
    val dataHora: Long = System.currentTimeMillis(),
    @ColumnInfo(name = "finalizado", defaultValue = "0")
    val finalizado: Boolean = false
)
