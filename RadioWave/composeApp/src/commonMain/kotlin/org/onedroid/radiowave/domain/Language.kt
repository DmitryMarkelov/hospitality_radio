package org.onedroid.radiowave.domain

data class Language(
    val name: String,
    val stationCount: Int,
    val iso: String? = null
)
