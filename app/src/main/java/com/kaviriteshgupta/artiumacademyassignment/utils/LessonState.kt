package com.kaviriteshgupta.artiumacademyassignment.utils

import com.kaviriteshgupta.artiumacademyassignment.domain.model.Lesson

sealed class LessonState {
    object Loading : LessonState()
    data class Success(val lessons: List<Lesson>) : LessonState()
    data class Error(val message: String) : LessonState()
}
