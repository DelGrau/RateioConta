package br.edu.utfpr.delgrau.rateioconta.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import br.edu.utfpr.delgrau.rateioconta.ui.theme.RateioContaTheme


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomAppBar(title: String = "Traz a conta", subtitle: String = "Divisão dos pedidos da noite") {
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


@Preview(showBackground = false)
@Composable
fun CustomAppBarPreview() {
    RateioContaTheme {
        CustomAppBar()
    }
}
