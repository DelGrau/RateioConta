package br.edu.utfpr.delgrau.rateioconta.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.edu.utfpr.delgrau.rateioconta.ui.theme.RateioContaTheme

@Composable
fun MenuButton(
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

@Preview(showBackground = true)
@Composable
fun MenuButtonPreview() {
    RateioContaTheme {
        MenuButton(
            onClick = {}
        )
    }
}