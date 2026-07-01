package com.example.ifsclookup.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.ifsclookup.data.repository.DataSource
import com.example.ifsclookup.data.repository.IfscRepository
import com.example.ifsclookup.data.repository.LookupResult
import com.example.ifsclookup.domain.BankDetails
import kotlinx.coroutines.launch

data class IfscUiState(
    val query: String = "",
    val isLoading: Boolean = false,
    val bankDetails: BankDetails? = null,
    val sourceLabel: String? = null,
    val errorMessage: String? = null,
    val recentLookups: List<BankDetails> = emptyList()
)

class IfscLookupViewModel(
    private val repository: IfscRepository
) : ViewModel() {
    var uiState = androidx.compose.runtime.mutableStateOf(IfscUiState())
        private set

    init {
        refreshRecentLookups()
    }

    fun onQueryChanged(query: String) {
        val normalized = query
            .uppercase()
            .filter { it.isLetterOrDigit() }
            .take(11)

        uiState.value = uiState.value.copy(
            query = normalized,
            errorMessage = null
        )
    }

    fun search() {
        val ifsc = uiState.value.query
        if (uiState.value.isLoading) return

        viewModelScope.launch {
            uiState.value = uiState.value.copy(
                isLoading = true,
                errorMessage = null,
                sourceLabel = null
            )

            when (val result = repository.lookup(ifsc)) {
                is LookupResult.Success -> {
                    uiState.value = uiState.value.copy(
                        isLoading = false,
                        bankDetails = result.bankDetails,
                        sourceLabel = result.source.toLabel(),
                        errorMessage = null
                    )
                    refreshRecentLookups()
                }

                is LookupResult.Error -> {
                    uiState.value = uiState.value.copy(
                        isLoading = false,
                        bankDetails = null,
                        sourceLabel = null,
                        errorMessage = result.message
                    )
                }
            }
        }
    }

    fun useRecentLookup(ifsc: String) {
        onQueryChanged(ifsc)
        search()
    }

    private fun refreshRecentLookups() {
        viewModelScope.launch {
            uiState.value = uiState.value.copy(
                recentLookups = repository.recentLookups()
            )
        }
    }

    private fun DataSource.toLabel(): String {
        return when (this) {
            DataSource.Network -> "Live API result"
            DataSource.Cache -> "Offline cache result"
        }
    }
}

class IfscLookupViewModelFactory(
    private val repository: IfscRepository
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(IfscLookupViewModel::class.java)) {
            return IfscLookupViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}
