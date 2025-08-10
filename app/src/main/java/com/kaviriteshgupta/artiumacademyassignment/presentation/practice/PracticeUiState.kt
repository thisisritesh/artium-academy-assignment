package com.kaviriteshgupta.artiumacademyassignment.presentation.practice

import com.kaviriteshgupta.artiumacademyassignment.domain.model.UploadState

data class PracticeUiState(
    val isRecording: Boolean = false,
    val filePath: String = "",
    val uploadState: UploadState = UploadState.Idle
)