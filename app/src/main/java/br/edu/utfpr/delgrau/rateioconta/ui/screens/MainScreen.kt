package br.edu.utfpr.delgrau.rateioconta.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import br.edu.utfpr.delgrau.rateioconta.ui.components.CustomAppBar
import br.edu.utfpr.delgrau.rateioconta.ui.components.MenuButton
import br.edu.utfpr.delgrau.rateioconta.ui.theme.RateioContaTheme

@Composable
fun MainScreen(
    modifier: Modifier = Modifier,
    onNavigateToCadastro: () -> Unit,
    onNavigateToDespesa: () -> Unit,
    onNavigateToRateio: () -> Unit,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
    ) {
        MenuButton(
            modifier = Modifier,
            text = "Cadastro de Pessoas",
            onClick = onNavigateToCadastro
        )

        MenuButton(
            modifier = Modifier,
            text = "Lançar Despesas",
            onClick = onNavigateToDespesa
        )

        MenuButton(
            modifier = Modifier,
            text = "Ratear Conta",
            onClick = onNavigateToRateio
        )
    }
}

@Preview(showSystemUi = true, showBackground = true)
@Composable
fun MainScreenPreview() {
    RateioContaTheme {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = { CustomAppBar() }
        ) { innerPadding ->
            MainScreen(
                modifier = Modifier.padding(innerPadding),
                onNavigateToCadastro = {},
                onNavigateToDespesa = {},
                onNavigateToRateio = {}
            )
        }
    }
}