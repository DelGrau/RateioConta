package br.edu.utfpr.delgrau.rateioconta.data.local.entity

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.ForeignKey
import androidx.room3.Index
import androidx.room3.PrimaryKey

@Entity(
    tableName = "evento_pessoas",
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
            onDelete = ForeignKey.RESTRICT
        )
    ],
    indices = [
        Index(value = ["evento_id", "pessoa_id"], unique = true),
        Index(value = ["pessoa_id"])
    ]
)
data class EventoPessoa(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    @ColumnInfo(name = "evento_id")
    val eventoId: Long,
    @ColumnInfo(name = "pessoa_id")
    val pessoaId: Long
)
