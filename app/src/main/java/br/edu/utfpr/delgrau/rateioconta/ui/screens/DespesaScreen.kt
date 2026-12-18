package br.edu.utfpr.delgrau.rateioconta.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.edu.utfpr.delgrau.rateioconta.data.local.entity.Pessoa
import br.edu.utfpr.delgrau.rateioconta.ui.components.CustomAppBar
import br.edu.utfpr.delgrau.rateioconta.ui.components.MenuButton
import br.edu.utfpr.delgrau.rateioconta.ui.theme.RateioContaTheme
import br.edu.utfpr.delgrau.rateioconta.ui.util.parseValorParaCentavos

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DespesaScreen(
    modifier: Modifier = Modifier,
    pessoasDoEvento: List<Pessoa> = emptyList(),
    compartilhada: Boolean = true,
    onAdicionarDespesa: (valorCentavos: Long, ehCompartilhada: Boolean, pessoaId: Long?) -> Unit = { _, _, _ -> }
) {
    var value by remember { mutableStateOf("") }
    var despesaCompartilhada by remember { mutableStateOf(compartilhada) }
    var dropdownExpanded by remember { mutableStateOf(false) }
    var pessoaSelecionadaId by remember { mutableStateOf<Long?>(null) }
    var mensagemErro by remember { mutableStateOf<String?>(null) }

    val pessoaSelecionada = pessoasDoEvento.firstOrNull { it.id == pessoaSelecionadaId }
        ?: pessoasDoEvento.firstOrNull()

    Column(
        modifier = modifier
            .fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        OutlinedTextField(
            value = value,
            onValueChange = {
                value = it
                mensagemErro = null
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp),
            label = { Text("Valor (R$)") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .toggleable(
                    value = despesaCompartilhada,
                    role = Role.Checkbox,
                    onValueChange = {
                        despesaCompartilhada = it
                        mensagemErro = null
                    }
                )
                .padding(horizontal = 8.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Checkbox(
                checked = despesaCompartilhada,
                onCheckedChange = null
            )

            Text("Despesa compartilhada")
        }

        if (!despesaCompartilhada) {
            if (pessoasDoEvento.isEmpty()) {
                Text(
                    text = "Cadastre pessoas no evento para lançar uma despesa individual.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(horizontal = 12.dp)
                )
            } else {
                ExposedDropdownMenuBox(
                    expanded = dropdownExpanded,
                    onExpandedChange = { dropdownExpanded = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp)
                ) {
                    OutlinedTextField(
                        value = pessoaSelecionada?.nome.orEmpty(),
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Quem paga") },
                        trailingIcon = {
                            ExposedDropdownMenuDefaults.TrailingIcon(expanded = dropdownExpanded)
                        },
                        modifier = Modifier
                            .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable)
                            .fillMaxWidth()
                    )

                    ExposedDropdownMenu(
                        expanded = dropdownExpanded,
                        onDismissRequest = { dropdownExpanded = false }
                    ) {
                        pessoasDoEvento.forEach { pessoa ->
                            DropdownMenuItem(
                                text = { Text(pessoa.nome) },
                                onClick = {
                                    pessoaSelecionadaId = pessoa.id
                                    dropdownExpanded = false
                                }
                            )
                        }
                    }
                }
            }
        }

        mensagemErro?.let { erro ->
            Text(
                text = erro,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(horizontal = 12.dp)
            )
        }

        MenuButton(
            text = "Adicionar Despesa",
            onClick = {
                val valorCentavos = parseValorParaCentavos(value)
                when {
                    valorCentavos == null || valorCentavos <= 0L -> {
                        mensagemErro = "Informe um valor válido maior que zero."
                    }
                    !despesaCompartilhada && pessoaSelecionada == null -> {
                        mensagemErro = "Selecione quem vai pagar esta despesa."
                    }
                    else -> {
                        onAdicionarDespesa(
                            valorCentavos,
                            despesaCompartilhada,
                            if (despesaCompartilhada) null else pessoaSelecionada?.id
                        )
                        value = ""
                        mensagemErro = null
                    }
                }
            }
        )
    }
}

@Preview(showSystemUi = true, showBackground = true)
@Composable
fun DespesaScreenPreview() {
    RateioContaTheme {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = {
                CustomAppBar(
                    "Pedido",
                    "O que entra na conta"
                )
            }
        ) { innerPadding ->
            DespesaScreen(
                modifier = Modifier.padding(innerPadding),
                pessoasDoEvento = listOf(
                    Pessoa(id = 1, nome = "Ana"),
                    Pessoa(id = 2, nome = "Bruno")
                ),
                compartilhada = false
            )
        }
    }
}