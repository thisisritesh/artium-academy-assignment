package com.kaviriteshgupta.artiumacademyassignment.data.netwok

import com.kaviriteshgupta.artiumacademyassignment.domain.model.LessonsResponse
import retrofit2.http.GET

interface LessonsApiService {
    @GET("b/7JF5")
    suspend fun getLessons(): LessonsResponse
}