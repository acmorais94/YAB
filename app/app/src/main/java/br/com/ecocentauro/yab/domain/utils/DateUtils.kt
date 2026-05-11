@file:Suppress("SpellCheckingInspection")

package br.com.ecocentauro.yab.domain.utils

import java.text.SimpleDateFormat
import java.util.*

fun Long.toIsoString(): String {
    val sdf = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSXXX", Locale.getDefault()).apply {
        timeZone = TimeZone.getTimeZone("UTC")
    }
    return sdf.format(Date(this))
}

fun String.toEpochMilli(): Long {
    val correctedDateString = this.replace(',', '.')
    val sdf = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSXXX", Locale.getDefault()).apply {
        timeZone = TimeZone.getTimeZone("UTC")
    }
    return sdf.parse(correctedDateString)?.time ?: 0L
}
