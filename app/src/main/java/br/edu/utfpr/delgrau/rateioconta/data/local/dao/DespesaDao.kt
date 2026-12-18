package br.edu.utfpr.delgrau.rateioconta.data.local.dao

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.Query
import br.edu.utfpr.delgrau.rateioconta.data.local.entity.Despesa
import kotlinx.coroutines.flow.Flow

@Dao
interface DespesaDao {

    @Insert
    suspend fun inserir(despesa: Despesa): Long

    @Delete
    suspend fun deletar(despesa: Despesa)

    @Query("SELECT * FROM despesas WHERE evento_id = :eventoId ORDER BY id DESC")
    fun observarDespesasDoEvento(eventoId: Long): Flow<List<Despesa>>
}
