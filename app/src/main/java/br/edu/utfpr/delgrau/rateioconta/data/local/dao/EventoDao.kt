package br.edu.utfpr.delgrau.rateioconta.data.local.dao

import androidx.room3.Dao
import androidx.room3.Insert
import androidx.room3.Query
import br.edu.utfpr.delgrau.rateioconta.data.local.entity.Evento
import kotlinx.coroutines.flow.Flow

@Dao
interface EventoDao {

    @Insert
    suspend fun inserir(evento: Evento): Long

    @Query("SELECT * FROM eventos WHERE finalizado = 0 ORDER BY id DESC LIMIT 1")
    suspend fun buscarUltimoAberto(): Evento?

    @Query("SELECT * FROM eventos WHERE finalizado = 0 ORDER BY id DESC LIMIT 1")
    fun observarUltimoAberto(): Flow<Evento?>

    @Query("UPDATE eventos SET finalizado = 1 WHERE id = :eventoId")
    suspend fun finalizar(eventoId: Long)
}
