package com.darshan.arogyanidhi.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.darshan.arogyanidhi.data.EligibilityRepository
import com.darshan.arogyanidhi.ui.quiz.QuizViewModel
import com.darshan.arogyanidhi.ui.result.ResultViewModel

class AppViewModelFactory(private val repository: EligibilityRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(QuizViewModel::class.java) -> QuizViewModel(repository) as T
            modelClass.isAssignableFrom(ResultViewModel::class.java) -> ResultViewModel(repository) as T
            else -> throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}
