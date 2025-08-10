package com.kaviriteshgupta.artiumacademyassignment.domain.model

import com.google.gson.annotations.SerializedName
data class LessonsResponse(
    @SerializedName("lessons")
    val lessons: List<Lesson>?
)
