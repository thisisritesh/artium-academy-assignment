package com.kaviriteshgupta.artiumacademyassignment.presentation.lessonlist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kaviriteshgupta.artiumacademyassignment.domain.usecase.GetLessonsUseCase
import com.kaviriteshgupta.artiumacademyassignment.utils.LessonState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LessonsViewModel @Inject constructor(
    private val getLessonsUseCase: GetLessonsUseCase
) : ViewModel() {

    private val _lessonState = MutableStateFlow<LessonState>(LessonState.Loading)
    val lessonState: StateFlow<LessonState> = _lessonState

    init {
        loadLessons()
    }

    fun loadLessons() {
        viewModelScope.launch {
            _lessonState.value = LessonState.Loading
            try {
                val lessons = getLessonsUseCase.invoke()
                _lessonState.value = LessonState.Success(lessons)
            } catch (e: Exception) {
                _lessonState.value = LessonState.Error(e.localizedMessage ?: "Unknown Error")
            }
        }
    }


}