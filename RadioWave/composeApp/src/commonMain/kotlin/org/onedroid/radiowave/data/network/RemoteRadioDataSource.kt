package org.onedroid.radiowave.data.network

import org.onedroid.radiowave.data.dto.RadioSearchResponseDto
import org.onedroid.radiowave.data.dto.CountryDto
import org.onedroid.radiowave.data.dto.LanguageDto
import org.onedroid.radiowave.app.utils.DataError
import org.onedroid.radiowave.app.utils.Result

interface RemoteRadioDataSource {
    suspend fun searchRadio(
        query: String,
        resultLimit: Int? = 50,
        countryCodes: List<String>? = null,
        languages: List<String>? = null
    ): Result<List<RadioSearchResponseDto>, DataError.Remote>

    suspend fun fetchRadios(
        offset: Int,
        limit: Int,
        countryCodes: List<String>? = null,
        languages: List<String>? = null
    ): Result<List<RadioSearchResponseDto>, DataError.Remote>

    suspend fun getCountries(): Result<List<CountryDto>, DataError.Remote>

    suspend fun getLanguages(): Result<List<LanguageDto>, DataError.Remote>
}