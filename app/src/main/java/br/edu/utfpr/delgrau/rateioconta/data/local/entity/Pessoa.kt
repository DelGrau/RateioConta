package br.edu.utfpr.delgrau.rateioconta.data.local.entity

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.Index
import androidx.room3.PrimaryKey

@Entity(
    tableName = "pessoas",
    indices = [Index(value = ["nome"], unique = true)]
)
data class Pessoa(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    @ColumnInfo(name = "nome", collate = ColumnInfo.NOCASE)
    val nome: String
)
