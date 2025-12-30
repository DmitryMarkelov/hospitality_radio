package org.onedroid.radiowave.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class LanguageDto(
    @SerialName("name")
    val name: String,
    @SerialName("stationcount")
    val stationCount: Int,
    @SerialName("iso_639")
    val iso: String? = null
)
