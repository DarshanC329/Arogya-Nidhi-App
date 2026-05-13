package com.darshan.arogyanidhi.ui.quiz

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.darshan.arogyanidhi.data.EligibilityEngine
import com.darshan.arogyanidhi.data.EligibilityRepository
import com.darshan.arogyanidhi.db.EligibilityRecordEntity
import com.darshan.arogyanidhi.model.QuestionAnswers
import kotlinx.coroutines.launch

class QuizViewModel(private val repository: EligibilityRepository) : ViewModel() {

    private val _submissionDone = MutableLiveData(false)
    val submissionDone: LiveData<Boolean> = _submissionDone

    fun submitAnswers(answers: QuestionAnswers) {
        viewModelScope.launch {
            val result = EligibilityEngine.evaluate(answers)
            val record = EligibilityRecordEntity(
                incomeAnnual = answers.incomeAnnual,
                hasBplCard = answers.hasBplCard,
                familySize = answers.familySize,
                age = answers.age,
                occupation = answers.occupation,
                district = answers.district,
                eligibleSchemeNames = result.eligibleSchemes.joinToString("|") { it.name },
                checklist = result.checklist.joinToString("|"),
                message = result.message
            )
            repository.insert(record)
            _submissionDone.postValue(true)
        }
    }

    fun clearSubmissionFlag() {
        _submissionDone.value = false
    }
}
