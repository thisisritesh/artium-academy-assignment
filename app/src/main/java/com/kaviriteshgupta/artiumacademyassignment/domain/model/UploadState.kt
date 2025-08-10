package com.kaviriteshgupta.artiumacademyassignment.domain.model

sealed class UploadState {
    object Idle : UploadState()
    data class Uploading(val progress: Int) : UploadState()
    object Success : UploadState()
    data class Failure(val reason: String? = null) : UploadState()
}