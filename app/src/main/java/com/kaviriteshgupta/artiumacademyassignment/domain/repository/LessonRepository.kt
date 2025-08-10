package com.kaviriteshgupta.artiumacademyassignment.domain.repository

import com.kaviriteshgupta.artiumacademyassignment.domain.model.Lesson

interface LessonRepository {

    suspend fun getLessons(): List<Lesson>

}