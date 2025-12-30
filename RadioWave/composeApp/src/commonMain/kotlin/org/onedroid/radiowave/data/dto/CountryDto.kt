package org.onedroid.radiowave.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CountryDto(
    @SerialName("name")
    val name: String,
    @SerialName("iso_3166_1")
    val iso: String,
    @SerialName("stationcount")
    val stationCount: Int
)
