package br.edu.utfpr.delgrau.rateioconta.data.local.dao

import androidx.room3.Dao
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.Query
import br.edu.utfpr.delgrau.rateioconta.data.local.entity.EventoPessoa
import br.edu.utfpr.delgrau.rateioconta.data.local.entity.Pessoa
import kotlinx.coroutines.flow.Flow

@Dao
interface EventoPessoaDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun vincular(eventoPessoa: EventoPessoa): Long

    @Query("DELETE FROM evento_pessoas WHERE evento_id = :eventoId AND pessoa_id = :pessoaId")
    suspend fun desvincular(eventoId: Long, pessoaId: Long)

    @Query(
        """
        SELECT p.* FROM pessoas p
        INNER JOIN evento_pessoas ep ON ep.pessoa_id = p.id
        WHERE ep.evento_id = :eventoId
        ORDER BY p.nome ASC
        """
    )
    fun observarPessoasDoEvento(eventoId: Long): Flow<List<Pessoa>>
}
