package br.edu.utfpr.delgrau.rateioconta.ui.util

import java.text.NumberFormat
import java.util.Locale
import kotlin.math.roundToLong

fun parseValorParaCentavos(texto: String): Long? {
    val normalizado = texto.trim().replace(",", ".")
    val valor = normalizado.toDoubleOrNull() ?: return null
    return (valor * 100.0).roundToLong()
}

fun formatarCentavos(valorCentavos: Long): String {
    val formato = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("pt-BR"))
    return formato.format(valorCentavos / 100.0)
}