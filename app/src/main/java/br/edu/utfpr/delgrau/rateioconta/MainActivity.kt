package br.edu.utfpr.delgrau.rateioconta

import android.os.Bundle
import android.widget.Spinner
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.capitalize
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.intl.Locale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import br.edu.utfpr.delgrau.rateioconta.ui.theme.RateioContaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val repository = (application as RateioContaApplication).repository

        setContent {
            RateioContaTheme {

                val navController = rememberNavController()

                NavHost(
                    navController,
                    startDestination = "home"
                ) {
                    composable (
                        "home"/*,
                        exitTransition = {
                            slideOutHorizontally (targetOffsetX = { -it }) + fadeOut()
                        },
                        popEnterTransition = {
                            slideInHorizontally (initialOffsetX = { -it }) + fadeIn()
                        }
                        */
                    ) {
                        Scaffold (
                            modifier = Modifier.fillMaxSize(),
                            topBar = { CustomAppBar() }
                        ) { innerPadding ->
                            MainScreen (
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

                    composable ("cadastro") {
                        Scaffold (
                            modifier = Modifier.fillMaxSize(),
                            topBar = { CustomAppBar(
                                "Quem paga",
                                "Cadastre os pagadores"
                                ) }
                        ) { innerPadding ->
                            CadastroScreen (
                                modifier = Modifier.padding(innerPadding)
                            )
                        }
                    }

                    composable ("despesa") {
                        Scaffold(
                            modifier = Modifier.fillMaxSize(),
                            topBar = { CustomAppBar(
                                "Pedido",
                                "O que entra na conta"
                            ) }
                        ) { innerPadding ->
                            DespesaScreen (
                                modifier = Modifier.padding(innerPadding)
                            )
                        }

                    }

                    composable ("rateio") {
                        Scaffold(
                            modifier = Modifier.fillMaxSize(),
                            topBar = { CustomAppBar(
                                "A conta",
                                "Quanto cada um paga"
                            ) }
                        ) { innerPadding ->
                            RateioScreen (
                                modifier = Modifier.padding(innerPadding)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun MainScreen (
    modifier: Modifier = Modifier,
    onNavigateToCadastro: () -> Unit,
    onNavigateToDespesa: () -> Unit,
    onNavigateToRateio: () -> Unit,
    ) {

    Column (
        modifier = modifier
            .fillMaxSize()
    ){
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

@Composable
fun CadastroScreen (modifier: Modifier = Modifier) {
    var name by remember { mutableStateOf("") }

    Column (
        modifier = Modifier
            .fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            modifier = modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp),
            label = { Text("Nome") }
        )

        MenuButton(text = "Cadastrar") { }
    }
}

@Composable
fun DespesaScreen (modifier: Modifier = Modifier, compartilhada: Boolean = true) {
    var value by remember { mutableStateOf("") }
    var despesaCompartilhada by remember { mutableStateOf(compartilhada) }

    Column (
        modifier = Modifier
            .fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(8.dp, )
    ) {
        OutlinedTextField(
            value = value,
            onValueChange = { value = it },
            modifier = modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp),
            label = { Text("Valor") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .toggleable(
                    value = despesaCompartilhada,
                    role = Role.Checkbox,
                    onValueChange = { despesaCompartilhada = it }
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
            Column (
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Aqui vai um Spinner")
            }
        }

        MenuButton (
            text = "Adicionar Despesa",
            onClick ={ /* onAddDespesa */ }
        )

    }
}

@Composable
fun RateioScreen (modifier: Modifier = Modifier) {

    Column(
        modifier = modifier
            .fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) { }
}

@Composable
fun MenuButton (
    modifier: Modifier = Modifier,
    text: String = "Button Text Placeholder",
    onClick: () -> Unit
) {
    Button(
        shape = RoundedCornerShape(4.dp),
        modifier = modifier
            .padding(8.dp)
            .fillMaxWidth()
            .height(48.dp),
        onClick = onClick
    ) {
        Text(text)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomAppBar (title: String = "Traz a conta", subtitle: String = "Divisão dos pedidos da noite") {
    CenterAlignedTopAppBar(
        title = {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = title,
                    style = TextStyle(
                        fontWeight = FontWeight.Bold,
                        fontSize = 26.sp
                    )
                )
                if (subtitle.isNotEmpty()) {
                    Text(
                        text = subtitle,
                        style = TextStyle(
                            fontSize = 14.sp
                        )
                    )
                }
            }
        }
    )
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
                modifier = Modifier.padding(innerPadding)
            )
        }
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
                compartilhada = false
            )
        }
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
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MenuButtonPreview() {
    RateioContaTheme {
        MenuButton(
            onClick = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
fun CustomAppBarPreview() {
    RateioContaTheme {
        CustomAppBar()
    }
}