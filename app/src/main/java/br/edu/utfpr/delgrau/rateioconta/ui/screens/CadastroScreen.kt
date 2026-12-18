package br.edu.utfpr.delgrau.rateioconta.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.edu.utfpr.delgrau.rateioconta.data.local.entity.Pessoa
import br.edu.utfpr.delgrau.rateioconta.ui.components.CustomAppBar
import br.edu.utfpr.delgrau.rateioconta.ui.components.MenuButton
import br.edu.utfpr.delgrau.rateioconta.ui.theme.RateioContaTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CadastroScreen(
    modifier: Modifier = Modifier,
    catalogoPessoas: List<Pessoa> = emptyList(),
    pessoasDoEvento: List<Pessoa> = emptyList(),
    onAdicionarPessoa: (String) -> Unit = {},
    onRemoverPessoa: (Long) -> Unit = {}
) {
    var name by remember { mutableStateOf("") }
    var expanded by remember { mutableStateOf(false) }

    val sugestoes = remember(name, catalogoPessoas, pessoasDoEvento) {
        val idsNoEvento = pessoasDoEvento.map { it.id }.toSet()
        val termo = name.trim()
        catalogoPessoas.filter { pessoa ->
            pessoa.id !in idsNoEvento &&
                    (termo.isEmpty() || pessoa.nome.contains(termo, ignoreCase = true))
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        ExposedDropdownMenuBox(
            expanded = expanded && sugestoes.isNotEmpty(),
            onExpandedChange = { expanded = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp)
        ) {
            OutlinedTextField(
                value = name,
                onValueChange = {
                    name = it
                    expanded = true
                },
                modifier = Modifier
                    .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryEditable)
                    .fillMaxWidth(),
                label = { Text("Nome") },
                singleLine = true
            )

            ExposedDropdownMenu(
                expanded = expanded && sugestoes.isNotEmpty(),
                onDismissRequest = { expanded = false }
            ) {
                sugestoes.forEach { pessoa ->
                    DropdownMenuItem(
                        text = { Text(pessoa.nome) },
                        onClick = {
                            name = pessoa.nome
                            expanded = false
                        }
                    )
                }
            }
        }

        MenuButton(text = "Cadastrar") {
            if (name.isNotBlank()) {
                onAdicionarPessoa(name)
                name = ""
                expanded = false
            }
        }

        if (pessoasDoEvento.isNotEmpty()) {
            Text(
                text = "Participantes do evento (${pessoasDoEvento.size})",
                style = MaterialTheme.typography.titleSmall,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
            )

            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {
                items(pessoasDoEvento, key = { it.id }) { pessoa ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(text = pessoa.nome)
                        TextButton(onClick = { onRemoverPessoa(pessoa.id) }) {
                            Text("Remover")
                        }
                    }
                    HorizontalDivider()
                }
            }
        }
    }
}

@Preview(showSystemUi = true, showBackground = true)
@Composable
fun CadastroScreenPreview() {
    RateioContaTheme {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = {
                CustomAppBar(
                    "Quem paga",
                    "Cadastre os pagadores"
                )
            }
        ) { innerPadding ->
            CadastroScreen(
                modifier = Modifier.padding(innerPadding),
                pessoasDoEvento = listOf(
                    Pessoa(id = 1, nome = "Ana"),
                    Pessoa(id = 2, nome = "Bruno")
                )
            )
        }
    }
}