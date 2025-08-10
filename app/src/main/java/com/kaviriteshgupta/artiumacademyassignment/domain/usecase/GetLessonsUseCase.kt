package com.kaviriteshgupta.artiumacademyassignment.domain.usecase

import com.kaviriteshgupta.artiumacademyassignment.domain.model.Lesson
import com.kaviriteshgupta.artiumacademyassignment.domain.repository.LessonRepository
import javax.inject.Inject

class GetLessonsUseCase @Inject constructor(private val repository: LessonRepository) {
    suspend operator fun invoke(): List<Lesson> {
        val lessons = repository.getLessons()
        return lessons
    }
}