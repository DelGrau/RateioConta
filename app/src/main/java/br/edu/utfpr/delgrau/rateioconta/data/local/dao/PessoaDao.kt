package br.edu.utfpr.delgrau.rateioconta.data.local.dao

import androidx.room3.Dao
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.Query
import br.edu.utfpr.delgrau.rateioconta.data.local.entity.Pessoa
import kotlinx.coroutines.flow.Flow

@Dao
interface PessoaDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun inserir(pessoa: Pessoa): Long

    @Query("SELECT * FROM pessoas WHERE nome = :nome LIMIT 1")
    suspend fun buscarPorNome(nome: String): Pessoa?

    @Query("SELECT * FROM pessoas ORDER BY nome ASC")
    fun observarTodas(): Flow<List<Pessoa>>

    @Query("SELECT * FROM pessoas WHERE nome LIKE '%' || :termo || '%' ORDER BY nome ASC")
    fun buscarPorTermo(termo: String): Flow<List<Pessoa>>
}
