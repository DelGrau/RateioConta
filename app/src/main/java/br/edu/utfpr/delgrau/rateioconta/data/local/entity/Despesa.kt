package br.edu.utfpr.delgrau.rateioconta.data.local.entity

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.ForeignKey
import androidx.room3.Index
import androidx.room3.PrimaryKey

@Entity(
    tableName = "despesas",
    foreignKeys = [
        ForeignKey(
            entity = Evento::class,
            parentColumns = ["id"],
            childColumns = ["evento_id"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = Pessoa::class,
            parentColumns = ["id"],
            childColumns = ["pessoa_id"],
            onDelete = ForeignKey.SET_NULL
        )
    ],
    indices = [
        Index(value = ["evento_id"]),
        Index(value = ["pessoa_id"])
    ]
)
data class Despesa(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    @ColumnInfo(name = "evento_id")
    val eventoId: Long,
    @ColumnInfo(name = "valor_centavos")
    val valorCentavos: Long,
    @ColumnInfo(name = "eh_compartilhada", defaultValue = "1")
    val ehCompartilhada: Boolean = true,
    @ColumnInfo(name = "pessoa_id")
    val pessoaId: Long? = null
)
