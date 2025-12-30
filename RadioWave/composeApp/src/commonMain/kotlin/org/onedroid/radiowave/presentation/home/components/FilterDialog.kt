package org.onedroid.radiowave.presentation.home.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import org.onedroid.radiowave.domain.Country
import org.onedroid.radiowave.domain.Language

@Composable
fun FilterDialog(
    countries: List<Country>,
    languages: List<Language>,
    countrySearchQuery: String,
    onCountrySearchQueryChange: (String) -> Unit,
    languageSearchQuery: String,
    onLanguageSearchQueryChange: (String) -> Unit,
    selectedCountries: List<Country>,
    selectedLanguages: List<Language>,
    isLoading: Boolean,
    onDismissRequest: () -> Unit,
    onApply: (List<Country>, List<Language>) -> Unit
) {
    var currentTabIndex by remember { mutableIntStateOf(0) }
    var tempSelectedCountries by remember { mutableStateOf(selectedCountries) }
    var tempSelectedLanguages by remember { mutableStateOf(selectedLanguages) }

    Dialog(
        onDismissRequest = onDismissRequest,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            shape = MaterialTheme.shapes.medium,
            color = MaterialTheme.colorScheme.surface
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                TabRow(selectedTabIndex = currentTabIndex) {
                    Tab(
                        selected = currentTabIndex == 0,
                        onClick = { currentTabIndex = 0 },
                        text = { Text("Countries") }
                    )
                    Tab(
                        selected = currentTabIndex == 1,
                        onClick = { currentTabIndex = 1 },
                        text = { Text("Languages") }
                    )
                }

                // Search Bar
                OutlinedTextField(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    value = if (currentTabIndex == 0) countrySearchQuery else languageSearchQuery,
                    onValueChange = {
                        if (currentTabIndex == 0) onCountrySearchQueryChange(it) else onLanguageSearchQueryChange(it)
                    },
                    placeholder = { Text("Search...") },
                    leadingIcon = { Icon(Icons.Default.Search, null) },
                    singleLine = true
                )

                if (isLoading) {
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth(),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        CircularProgressIndicator()
                    }
                } else {
                    LazyColumn(modifier = Modifier.weight(1f)) {
                        if (currentTabIndex == 0) {
                            items(countries) { country ->
                                FilterItem(
                                    text = "${country.iso.emojiFlag()} ${country.name} (${country.stationCount})",
                                    isSelected = tempSelectedCountries.contains(country),
                                    onToggle = {
                                        tempSelectedCountries = if (tempSelectedCountries.contains(country)) {
                                            tempSelectedCountries - country
                                        } else {
                                            tempSelectedCountries + country
                                        }
                                    }
                                )
                                HorizontalDivider()
                            }
                        } else {
                            items(languages) { language ->
                                FilterItem(
                                    text = "${language.name} (${language.stationCount})",
                                    isSelected = tempSelectedLanguages.contains(language),
                                    onToggle = {
                                        tempSelectedLanguages = if (tempSelectedLanguages.contains(language)) {
                                            tempSelectedLanguages - language
                                        } else {
                                            tempSelectedLanguages + language
                                        }
                                    }
                                )
                                HorizontalDivider()
                            }
                        }
                    }
                }

                // Select All / Deselect All buttons
                if (!isLoading) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(
                            onClick = {
                                if (currentTabIndex == 0) {
                                    tempSelectedCountries = countries
                                } else {
                                    tempSelectedLanguages = languages
                                }
                            },
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("Select All")
                        }
                        Button(
                            onClick = {
                                if (currentTabIndex == 0) {
                                    tempSelectedCountries = emptyList()
                                } else {
                                    tempSelectedLanguages = emptyList()
                                }
                            },
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("Deselect All")
                        }
                    }
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.End
                ) {
                    Button(onClick = onDismissRequest, modifier = Modifier.padding(end = 8.dp)) {
                        Text("Cancel")
                    }
                    Button(onClick = { onApply(tempSelectedCountries, tempSelectedLanguages) }) {
                        Text("Apply")
                    }
                }
            }
        }
    }
}

@Composable
fun FilterItem(text: String, isSelected: Boolean, onToggle: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onToggle() }
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text)
        Checkbox(checked = isSelected, onCheckedChange = null)
    }
}

/**
 * Converts a standard ISO 3166-1 alpha-2 country code into its corresponding flag emoji.
 */
fun String.emojiFlag(): String {
    if (this.length != 2) return this
    val flagOffset = 0x1F1E6
    val asciiOffset = 0x41
    val firstChar = Character.codePointAt(this, 0) - asciiOffset + flagOffset
    val secondChar = Character.codePointAt(this, 1) - asciiOffset + flagOffset
    return String(Character.toChars(firstChar)) + String(Character.toChars(secondChar))
}
