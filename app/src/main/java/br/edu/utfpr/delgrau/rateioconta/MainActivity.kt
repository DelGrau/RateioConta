package br.edu.utfpr.delgrau.rateioconta

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import br.edu.utfpr.delgrau.rateioconta.ui.RateioViewModel
import br.edu.utfpr.delgrau.rateioconta.ui.components.CustomAppBar
import br.edu.utfpr.delgrau.rateioconta.ui.screens.CadastroScreen
import br.edu.utfpr.delgrau.rateioconta.ui.screens.DespesaScreen
import br.edu.utfpr.delgrau.rateioconta.ui.screens.MainScreen
import br.edu.utfpr.delgrau.rateioconta.ui.screens.RateioScreen
import br.edu.utfpr.delgrau.rateioconta.ui.theme.RateioContaTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val repository = (application as RateioContaApplication).repository

        setContent {
            RateioContaTheme {
                val navController = rememberNavController()
                val viewModel: RateioViewModel = viewModel(
                    factory = RateioViewModel.Factory(repository)
                )

                val catalogoPessoas by viewModel.catalogoPessoas.collectAsState()
                val pessoasDoEvento by viewModel.pessoasDoEvento.collectAsState()
                val resumoRateio by viewModel.resumoRateio.collectAsState()

                NavHost(
                    navController,
                    startDestination = "home"
                ) {
                    composable("home") {
                        Scaffold(
                            modifier = Modifier.fillMaxSize(),
                            topBar = { CustomAppBar() }
                        ) { innerPadding ->
                            MainScreen(
                                modifier = Modifier.padding(innerPadding),
                                onNavigateToCadastro = {
                                    navController.navigate("cadastro")
                                },
                                onNavigateToDespesa = {
                                    navController.navigate("despesa")
                                },
                                onNavigateToRateio = {
                                    navController.navigate("rateio")
                                }
                            )
                        }
                    }

                    composable("cadastro") {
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
                                catalogoPessoas = catalogoPessoas,
                                pessoasDoEvento = pessoasDoEvento,
                                onAdicionarPessoa = viewModel::adicionarPessoa,
                                onRemoverPessoa = viewModel::removerPessoaDoEvento
                            )
                        }
                    }

                    composable("despesa") {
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
                                pessoasDoEvento = pessoasDoEvento,
                                onAdicionarDespesa = viewModel::adicionarDespesa
                            )
                        }
                    }

                    composable("rateio") {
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
                                resumoRateio = resumoRateio,
                                onFinalizarEvento = {
                                    viewModel.finalizarEvento {
                                        navController.popBackStack("home", inclusive = false)
                                    }
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}