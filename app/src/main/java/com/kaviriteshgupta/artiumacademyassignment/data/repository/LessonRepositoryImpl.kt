package com.kaviriteshgupta.artiumacademyassignment.data.repository

import com.kaviriteshgupta.artiumacademyassignment.data.netwok.LessonsApiService
import com.kaviriteshgupta.artiumacademyassignment.domain.model.Lesson
import com.kaviriteshgupta.artiumacademyassignment.domain.repository.LessonRepository
import javax.inject.Inject

class LessonRepositoryImpl @Inject constructor(private val apiService: LessonsApiService) :
    LessonRepository {

    override suspend fun getLessons(): List<Lesson> {
        val response = apiService.getLessons()
        return response.lessons ?: emptyList()
    }

}