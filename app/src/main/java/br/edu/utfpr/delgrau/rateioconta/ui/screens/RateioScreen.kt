package br.edu.utfpr.delgrau.rateioconta.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.edu.utfpr.delgrau.rateioconta.data.local.entity.Pessoa
import br.edu.utfpr.delgrau.rateioconta.data.repository.RateioPessoaItem
import br.edu.utfpr.delgrau.rateioconta.data.repository.ResumoRateio
import br.edu.utfpr.delgrau.rateioconta.ui.components.CustomAppBar
import br.edu.utfpr.delgrau.rateioconta.ui.components.MenuButton
import br.edu.utfpr.delgrau.rateioconta.ui.theme.RateioContaTheme
import br.edu.utfpr.delgrau.rateioconta.ui.util.formatarCentavos

@Composable
fun RateioScreen(
    modifier: Modifier = Modifier,
    resumoRateio: ResumoRateio = ResumoRateio(),
    onFinalizarEvento: () -> Unit = {}
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = "Total do evento: ${formatarCentavos(resumoRateio.totalEventoCentavos)}",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Despesas compartilhadas: ${formatarCentavos(resumoRateio.totalCompartilhadoCentavos)}",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }

        if (resumoRateio.itens.isEmpty()) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Nenhuma pessoa cadastrada neste evento ainda.",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(resumoRateio.itens, key = { it.pessoa.id }) { item ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 8.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                Text(
                                    text = item.pessoa.nome,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "Compartilhada: ${formatarCentavos(item.cotaCompartilhadaCentavos)}",
                                    style = MaterialTheme.typography.bodySmall
                                )
                                Text(
                                    text = "Individual: ${formatarCentavos(item.individualCentavos)}",
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }

                            Text(
                                text = formatarCentavos(item.totalCentavos),
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }
        }

        MenuButton(
            modifier = modifier,
            text = "Finalizar Evento",
            onClick = onFinalizarEvento
        )
    }
}



@Preview(showSystemUi = true, showBackground = true)
@Composable
fun RateioScreenPreview() {
    RateioContaTheme {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = {
                CustomAppBar(
                    "A conta",
                    "Quanto cada um paga"
                )
            }
        ) { innerPadding ->
            RateioScreen(
                modifier = Modifier.padding(innerPadding),
                resumoRateio = ResumoRateio(
                    totalEventoCentavos = 13500L,
                    totalCompartilhadoCentavos = 10000L,
                    itens = listOf(
                        RateioPessoaItem(
                            pessoa = Pessoa(id = 1, nome = "Ana"),
                            cotaCompartilhadaCentavos = 5000L,
                            individualCentavos = 3500L,
                            totalCentavos = 8500L
                        ),
                        RateioPessoaItem(
                            pessoa = Pessoa(id = 2, nome = "Bruno"),
                            cotaCompartilhadaCentavos = 5000L,
                            individualCentavos = 0L,
                            totalCentavos = 5000L
                        )
                    )
                )
            )
        }
    }
}
