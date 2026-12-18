package br.edu.utfpr.delgrau.rateioconta.data.repository

import br.edu.utfpr.delgrau.rateioconta.data.local.AppDatabase
import br.edu.utfpr.delgrau.rateioconta.data.local.entity.Despesa
import br.edu.utfpr.delgrau.rateioconta.data.local.entity.Evento
import br.edu.utfpr.delgrau.rateioconta.data.local.entity.EventoPessoa
import br.edu.utfpr.delgrau.rateioconta.data.local.entity.Pessoa
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlin.math.roundToLong

data class RateioPessoaItem(
    val pessoa: Pessoa,
    val cotaCompartilhadaCentavos: Long,
    val individualCentavos: Long,
    val totalCentavos: Long
)

data class ResumoRateio(
    val totalEventoCentavos: Long = 0L,
    val totalCompartilhadoCentavos: Long = 0L,
    val itens: List<RateioPessoaItem> = emptyList()
)

class RateioRepository(database: AppDatabase) {

    private val pessoaDao = database.pessoaDao()
    private val eventoDao = database.eventoDao()
    private val eventoPessoaDao = database.eventoPessoaDao()
    private val despesaDao = database.despesaDao()

    suspend fun obterOuCriarEventoAtual(): Evento {
        val eventoAberto = eventoDao.buscarUltimoAberto()
        if (eventoAberto != null) {
            return eventoAberto
        }
        val novoEvento = Evento(
            dataHora = System.currentTimeMillis(),
            finalizado = false
        )
        val id = eventoDao.inserir(novoEvento)
        return novoEvento.copy(id = id)
    }

    fun observarCatalogoPessoas(): Flow<List<Pessoa>> = pessoaDao.observarTodas()

    fun observarPessoasDoEvento(eventoId: Long): Flow<List<Pessoa>> =
        eventoPessoaDao.observarPessoasDoEvento(eventoId)

    fun observarDespesasDoEvento(eventoId: Long): Flow<List<Despesa>> =
        despesaDao.observarDespesasDoEvento(eventoId)

    suspend fun adicionarPessoaAoEvento(eventoId: Long, nomeBruto: String) {
        val nome = nomeBruto.trim()
        if (nome.isBlank()) return

        val insertedId = pessoaDao.inserir(Pessoa(nome = nome))
        val pessoaId = if (insertedId != -1L) {
            insertedId
        } else {
            pessoaDao.buscarPorNome(nome)?.id ?: return
        }

        eventoPessoaDao.vincular(
            EventoPessoa(
                eventoId = eventoId,
                pessoaId = pessoaId
            )
        )
    }

    suspend fun removerPessoaDoEvento(eventoId: Long, pessoaId: Long) {
        eventoPessoaDao.desvincular(eventoId = eventoId, pessoaId = pessoaId)
    }

    suspend fun adicionarDespesa(
        eventoId: Long,
        valorCentavos: Long,
        ehCompartilhada: Boolean,
        pessoaId: Long?
    ) {
        if (valorCentavos <= 0L) return
        if (!ehCompartilhada && pessoaId == null) return

        despesaDao.inserir(
            Despesa(
                eventoId = eventoId,
                valorCentavos = valorCentavos,
                ehCompartilhada = ehCompartilhada,
                pessoaId = if (ehCompartilhada) null else pessoaId
            )
        )
    }

    fun observarResumoRateio(eventoId: Long): Flow<ResumoRateio> {
        return combine(
            eventoPessoaDao.observarPessoasDoEvento(eventoId),
            despesaDao.observarDespesasDoEvento(eventoId)
        ) { pessoas, despesas ->
            val totalEventoCentavos = despesas.sumOf { it.valorCentavos }
            val totalCompartilhadoCentavos = despesas
                .filter { it.ehCompartilhada }
                .sumOf { it.valorCentavos }

            val cotaCompartilhadaCentavos = if (pessoas.isEmpty()) {
                0L
            } else {
                (totalCompartilhadoCentavos.toDouble() / pessoas.size).roundToLong()
            }

            val itens = pessoas.map { pessoa ->
                val individualCentavos = despesas
                    .filter { !it.ehCompartilhada && it.pessoaId == pessoa.id }
                    .sumOf { it.valorCentavos }

                RateioPessoaItem(
                    pessoa = pessoa,
                    cotaCompartilhadaCentavos = cotaCompartilhadaCentavos,
                    individualCentavos = individualCentavos,
                    totalCentavos = cotaCompartilhadaCentavos + individualCentavos
                )
            }

            ResumoRateio(
                totalEventoCentavos = totalEventoCentavos,
                totalCompartilhadoCentavos = totalCompartilhadoCentavos,
                itens = itens
            )
        }
    }

    suspend fun finalizarEventoEAbrirNovo(eventoId: Long): Evento {
        eventoDao.finalizar(eventoId)
        return obterOuCriarEventoAtual()
    }
}
