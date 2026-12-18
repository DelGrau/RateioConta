package br.edu.utfpr.delgrau.rateioconta.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import br.edu.utfpr.delgrau.rateioconta.data.local.entity.Despesa
import br.edu.utfpr.delgrau.rateioconta.data.local.entity.Pessoa
import br.edu.utfpr.delgrau.rateioconta.data.repository.RateioRepository
import br.edu.utfpr.delgrau.rateioconta.data.repository.ResumoRateio
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@OptIn(ExperimentalCoroutinesApi::class)
class RateioViewModel(
    private val repository: RateioRepository
) : ViewModel() {

    private val _eventoAtualId = MutableStateFlow<Long?>(null)

    val catalogoPessoas: StateFlow<List<Pessoa>> = repository
        .observarCatalogoPessoas()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )

    val pessoasDoEvento: StateFlow<List<Pessoa>> = _eventoAtualId
        .filterNotNull()
        .flatMapLatest { eventoId -> repository.observarPessoasDoEvento(eventoId) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )

    val despesasDoEvento: StateFlow<List<Despesa>> = _eventoAtualId
        .filterNotNull()
        .flatMapLatest { eventoId -> repository.observarDespesasDoEvento(eventoId) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )

    val resumoRateio: StateFlow<ResumoRateio> = _eventoAtualId
        .filterNotNull()
        .flatMapLatest { eventoId -> repository.observarResumoRateio(eventoId) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = ResumoRateio()
        )

    init {
        viewModelScope.launch {
            val evento = repository.obterOuCriarEventoAtual()
            _eventoAtualId.value = evento.id
        }
    }

    fun adicionarPessoa(nome: String) {
        val eventoId = _eventoAtualId.value ?: return
        viewModelScope.launch {
            repository.adicionarPessoaAoEvento(eventoId = eventoId, nomeBruto = nome)
        }
    }

    fun removerPessoaDoEvento(pessoaId: Long) {
        val eventoId = _eventoAtualId.value ?: return
        viewModelScope.launch {
            repository.removerPessoaDoEvento(eventoId = eventoId, pessoaId = pessoaId)
        }
    }

    fun adicionarDespesa(
        valorCentavos: Long,
        ehCompartilhada: Boolean,
        pessoaId: Long?
    ) {
        val eventoId = _eventoAtualId.value ?: return
        viewModelScope.launch {
            repository.adicionarDespesa(
                eventoId = eventoId,
                valorCentavos = valorCentavos,
                ehCompartilhada = ehCompartilhada,
                pessoaId = pessoaId
            )
        }
    }

    fun finalizarEvento(onFinalizado: () -> Unit = {}) {
        val eventoId = _eventoAtualId.value ?: return
        viewModelScope.launch {
            val novoEvento = repository.finalizarEventoEAbrirNovo(eventoId)
            _eventoAtualId.value = novoEvento.id
            onFinalizado()
        }
    }

    class Factory(private val repository: RateioRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(RateioViewModel::class.java)) {
                return RateioViewModel(repository) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
        }
    }
}
