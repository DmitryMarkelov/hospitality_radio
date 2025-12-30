package org.onedroid.radiowave.data.repository

import androidx.sqlite.SQLiteException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.onedroid.radiowave.app.utils.DataError
import org.onedroid.radiowave.app.utils.EmptyResult
import org.onedroid.radiowave.app.utils.Result
import org.onedroid.radiowave.app.utils.map
import org.onedroid.radiowave.data.database.RadioWaveDao
import org.onedroid.radiowave.data.mappers.toRadio
import org.onedroid.radiowave.data.mappers.toRadioEntity
import org.onedroid.radiowave.data.network.RemoteRadioDataSource
import org.onedroid.radiowave.domain.Radio
import org.onedroid.radiowave.domain.Country
import org.onedroid.radiowave.domain.Language
import org.onedroid.radiowave.domain.RadioRepository
import org.onedroid.radiowave.data.mappers.toCountry
import org.onedroid.radiowave.data.mappers.toLanguage

class RadioRepositoryImpl(
    private val remoteRadioDataSource: RemoteRadioDataSource,
    private val radioWaveDao: RadioWaveDao
) : RadioRepository {
    override suspend fun searchRadios(
        query: String,
        countryCodes: List<String>?,
        languages: List<String>?
    ): Result<List<Radio>, DataError.Remote> {
        return remoteRadioDataSource.searchRadio(
            query = query,
            countryCodes = countryCodes,
            languages = languages
        ).map { responseDtoList ->
            responseDtoList.map { it.toRadio() }
        }
    }

    override suspend fun getRadios(
        offset: Int,
        limit: Int,
        countryCodes: List<String>?,
        languages: List<String>?
    ): Result<List<Radio>, DataError.Remote> {
        return remoteRadioDataSource.fetchRadios(
            offset = offset,
            limit = limit,
            countryCodes = countryCodes,
            languages = languages
        ).map { responseDtoList ->
            responseDtoList.map { it.toRadio() }
        }
    }

    override suspend fun getCountries(): Result<List<Country>, DataError.Remote> {
        return remoteRadioDataSource.getCountries().map { dtoList ->
            dtoList.map { it.toCountry() }
        }
    }

    override suspend fun getLanguages(): Result<List<Language>, DataError.Remote> {
        return remoteRadioDataSource.getLanguages().map { dtoList ->
            dtoList.map { it.toLanguage() }
        }
    }

    override suspend fun saveRadio(radio: Radio): EmptyResult<DataError.Local> {
        return try {
            radioWaveDao.upsert(
                radio.toRadioEntity(
                    isSaved = true
                )
            )
            Result.Success(Unit)
        } catch (e: SQLiteException) {
            Result.Error(DataError.Local.DISK_FULL)
        }
    }

    override suspend fun deleteFromSaved(id: String) {
        radioWaveDao.deleteSavedRadio(id)
    }

    override fun getSavedRadios(): Flow<List<Radio>> {
        return radioWaveDao.getSavedRadios().map { radioEntities ->
            radioEntities.sortedByDescending { it.timeStamp }.map { it.toRadio() }
        }
    }

    override suspend fun isSaved(id: String): Flow<Boolean> {
        return radioWaveDao.isSaved(id)
    }

    override suspend fun insertRecentlyUpdatedRadios(radios: List<Radio>): EmptyResult<DataError.Local> {
        return try {
            radioWaveDao.upsertRecentlyUpdatedRadios(radios.map { it.toRadioEntity() })
            Result.Success(Unit)
        } catch (e: SQLiteException) {
            Result.Error(DataError.Local.DISK_FULL)
        }
    }

    override fun getRecentlyUpdatedRadios(): Flow<List<Radio>> {
        return radioWaveDao.getAllRadios().map { radioEntities ->
            radioEntities.map { it.toRadio() }
        }
    }
}