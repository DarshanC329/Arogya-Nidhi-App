package com.darshan.arogyanidhi.ui.result

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.darshan.arogyanidhi.data.EligibilityRepository
import kotlinx.coroutines.launch

class ResultViewModel(private val repository: EligibilityRepository) : ViewModel() {

    private val _resultText = MutableLiveData("No result yet")
    val resultText: LiveData<String> = _resultText

    private val _schemesText = MutableLiveData("-")
    val schemesText: LiveData<String> = _schemesText

    private val _checklistText = MutableLiveData("-")
    val checklistText: LiveData<String> = _checklistText

    fun loadLatestResult() {
        viewModelScope.launch {
            val latest = repository.latestRecord()
            if (latest == null) {
                _resultText.postValue("No result found. Please submit quiz first.")
                _schemesText.postValue("-")
                _checklistText.postValue("-")
                return@launch
            }

            _resultText.postValue(latest.message)
            _schemesText.postValue(
                latest.eligibleSchemeNames
                    .split("|")
                    .filter { it.isNotBlank() }
                    .joinToString("\n") { "- $it" }
                    .ifBlank { "No eligible schemes" }
            )
            _checklistText.postValue(
                latest.checklist
                    .split("|")
                    .filter { it.isNotBlank() }
                    .joinToString("\n") { "- $it" }
                    .ifBlank { "No document checklist" }
            )
        }
    }
}
