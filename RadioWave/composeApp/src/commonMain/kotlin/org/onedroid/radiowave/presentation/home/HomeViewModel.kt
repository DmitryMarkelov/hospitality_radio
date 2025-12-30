package org.onedroid.radiowave.presentation.home

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import org.onedroid.radiowave.app.player.PlayerRepository
import org.onedroid.radiowave.app.utils.MAX_RADIO_TO_FETCH
import org.onedroid.radiowave.app.utils.SEARCH_TRIGGER_CHAR
import org.onedroid.radiowave.app.utils.UiText
import org.onedroid.radiowave.app.utils.onError
import org.onedroid.radiowave.app.utils.onSuccess
import org.onedroid.radiowave.data.mappers.toUiText
import org.onedroid.radiowave.domain.Radio
import org.onedroid.radiowave.domain.Country
import org.onedroid.radiowave.domain.Language
import org.onedroid.radiowave.domain.RadioRepository

class HomeViewModel(
    private val radioRepository: RadioRepository,
    val playerRepository: PlayerRepository
) : ViewModel() {

    private val cachedRadios = emptyList<Radio>()
    private var observeSaveJob: Job? = null
    private var searchJob: Job? = null

    var radios by mutableStateOf<List<Radio>>(emptyList())
        private set

    var savedRadios by mutableStateOf<List<Radio>>(emptyList())
        private set

    var isLoading by mutableStateOf(false)
        private set

    var errorMsg by mutableStateOf<UiText?>(null)
        private set

    var isSearchActive by mutableStateOf(false)
        private set

    var searchQuery by mutableStateOf("")
        private set

    var isSearchLoading by mutableStateOf(false)
        private set

    var searchErrorMsg by mutableStateOf<UiText?>(null)
        private set

    var searchResult by mutableStateOf<List<Radio>>(emptyList())
        private set

    var selectedRadio by mutableStateOf<Radio?>(null)
        private set

    var isPlaying by mutableStateOf(false)
        private set

    var isSaved by mutableStateOf(true)
        private set

    var isAboutDialogShowing by mutableStateOf(false)
        private set

    var isFilterDialogShowing by mutableStateOf(false)
        private set

    var availableCountries by mutableStateOf<List<Country>>(emptyList())
        private set

    var availableLanguages by mutableStateOf<List<Language>>(emptyList())
        private set

    var selectedCountries by mutableStateOf<List<Country>>(emptyList())
        private set

    var selectedLanguages by mutableStateOf<List<Language>>(emptyList())
        private set

    var areFiltersLoading by mutableStateOf(false)
        private set

    var countrySearchQuery by mutableStateOf("")
        private set

    var languageSearchQuery by mutableStateOf("")
        private set

    var filteredCountries by mutableStateOf<List<Country>>(emptyList())
        private set

    var filteredLanguages by mutableStateOf<List<Language>>(emptyList())
        private set

    private var offset by mutableStateOf(0)
    private var limit by mutableStateOf(MAX_RADIO_TO_FETCH)

    init {
        getRadios()
        observeSavedRadio()
        if (cachedRadios.isEmpty()) {
            observeSearchQuery()
        }
        observeFiltering()
        loadFilters()
    }

    fun toggleAboutDialog() {
        isAboutDialogShowing = !isAboutDialogShowing
    }

    fun toggleFilterDialog() {
        isFilterDialogShowing = !isFilterDialogShowing
    }

    fun updateCountrySearchQuery(query: String) {
        countrySearchQuery = query
    }

    fun updateLanguageSearchQuery(query: String) {
        languageSearchQuery = query
    }

    fun applyFilters(countries: List<Country>, languages: List<Language>) {
        selectedCountries = countries
        selectedLanguages = languages
        offset = 0
        radios = emptyList()
        getRadios()
    }

    private fun loadFilters() = viewModelScope.launch {
        areFiltersLoading = true
        // Launch both in parallel
        val countriesJob = launch {
            radioRepository.getCountries().onSuccess { availableCountries = it }
        }
        val languagesJob = launch {
            radioRepository.getLanguages().onSuccess { availableLanguages = it }
        }
        countriesJob.join()
        languagesJob.join()
        areFiltersLoading = false
    }

    private fun observeFiltering() = viewModelScope.launch {
        // Monitor available countries and update filtered list based on cross-filters and search query.
        launch {
            snapshotFlow { Triple(availableCountries, selectedLanguages, countrySearchQuery) }
                .collect { (countries, languages, query) ->
                     filteredCountries = if (countries.isEmpty()) {
                         emptyList()
                     } else {
                         countries.filter { country ->
                             // TODO: Implement strict cross-filtering once station metadata is available locally or via enhanced API.
                             // Current implementation is permissive to ensure usability without heavy client-side processing.
                             val matchesCrossFilter = true 
                             
                             val matchesSearch = if (query.isBlank()) true else country.name.contains(query, ignoreCase = true)
                             
                             matchesCrossFilter && matchesSearch
                         }
                     }
                }
        }
        
        // Monitor available languages and update filtered list.
        launch {
             snapshotFlow { Triple(availableLanguages, selectedCountries, languageSearchQuery) }
                .collect { (languages, countries, query) ->
                     filteredLanguages = if (languages.isEmpty()) {
                         emptyList()
                     } else {
                         languages.filter { language ->
                             // Permissive cross-filtering strategy.
                             val matchesCrossFilter = true

                             val matchesSearch = if (query.isBlank()) true else language.name.contains(query, ignoreCase = true)

                             matchesCrossFilter && matchesSearch
                         }
                     }
                }
        }
    }

    fun toggleSearch() {
        isSearchActive = !isSearchActive
    }

    fun play(streamUrl: String) {
        isPlaying = true
        playerRepository.play(streamUrl)
    }

    fun togglePlayPause() {
        isPlaying = !isPlaying
    }

    fun updateSearchQuery(query: String) {
        searchQuery = query
    }

    fun selectedRadio(radio: Radio) {
        observeSavedStatus(radio.id)
        selectedRadio = radio
    }

    fun getRadios() = viewModelScope.launch {
        isLoading = true
        radioRepository.getRadios(
            offset = offset,
            limit = limit,
            countryCodes = if (selectedCountries.isNotEmpty()) selectedCountries.map { it.iso } else null,
            languages = if (selectedLanguages.isNotEmpty()) selectedLanguages.map { it.name } else null
        ).onSuccess {
            val allRadios = radios + it
            isLoading = false
            radios = allRadios
            offset += limit
        }.onError { error ->
            errorMsg = error.toUiText()
            isLoading = false
        }
    }

    @OptIn(FlowPreview::class)
    private fun observeSearchQuery() {
        viewModelScope.launch {
            snapshotFlow { searchQuery }.distinctUntilChanged().debounce(500L).collect { query ->
                when {
                    query.isBlank() -> {
                        searchErrorMsg = null
                        searchResult = cachedRadios
                    }

                    query.length >= SEARCH_TRIGGER_CHAR -> {
                        searchJob?.cancel()
                        searchJob = searchRadios(query)
                    }
                }
            }
        }
    }

    private fun searchRadios(query: String) = viewModelScope.launch {
        isSearchLoading = true
        radioRepository.searchRadios(
            query = query,
            countryCodes = if (selectedCountries.isNotEmpty()) selectedCountries.map { it.iso } else null,
            languages = if (selectedLanguages.isNotEmpty()) selectedLanguages.map { it.name } else null
        ).onSuccess {
            isSearchLoading = false
            searchErrorMsg = null
            searchResult = it
        }.onError { error ->
            searchResult = emptyList()
            isSearchLoading = false
            searchErrorMsg = error.toUiText()
        }
    }

    private fun observeSavedRadio() {
        observeSaveJob?.cancel()
        observeSaveJob = radioRepository.getSavedRadios().onEach { radios ->
            savedRadios = radios
        }.launchIn(viewModelScope)
    }

    private fun observeSavedStatus(
        radioId: String
    ) = viewModelScope.launch {
        radioId.let { radioId ->
            radioRepository.isSaved(radioId).collect { isSaved ->
                this@HomeViewModel.isSaved = isSaved
            }
        }
    }

    fun saveRadio(radio: Radio) = viewModelScope.launch {
        observeSavedStatus(radio.id)
        if (isSaved) {
            radioRepository.deleteFromSaved(radio.id)
            return@launch
        } else {
            radioRepository.saveRadio(radio)
        }
    }

    override fun onCleared() {
        super.onCleared()
        playerRepository.onCleared()
    }
}