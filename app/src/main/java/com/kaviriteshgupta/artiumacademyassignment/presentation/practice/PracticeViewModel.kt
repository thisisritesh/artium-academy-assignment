package com.kaviriteshgupta.artiumacademyassignment.presentation.practice

import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kaviriteshgupta.artiumacademyassignment.domain.model.UploadState
import com.kaviriteshgupta.artiumacademyassignment.domain.usecase.RecordAudioUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PracticeViewModel @Inject constructor(
    private val recordAudioUseCase: RecordAudioUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(PracticeUiState())
    val uiState: StateFlow<PracticeUiState> = _uiState.asStateFlow()

    val showRecordButton: StateFlow<Boolean> = uiState
        .map { !it.isRecording && it.filePath.isEmpty() }
        .stateIn(viewModelScope, SharingStarted.Eagerly, true)

    val showStopButton: StateFlow<Boolean> = uiState
        .map { it.isRecording && it.filePath.isEmpty() }
        .stateIn(viewModelScope, SharingStarted.Eagerly, false)

    val showUploadButton: StateFlow<Boolean> = uiState
        .map { !it.isRecording && it.filePath.isNotEmpty() }
        .stateIn(viewModelScope, SharingStarted.Eagerly, false)

    fun startRecording() {
        viewModelScope.launch {
            _uiState.update { it.copy(isRecording = true, filePath = "") }
            recordAudioUseCase.start()
        }
    }

    fun stopRecording() {
        viewModelScope.launch {
            val path = recordAudioUseCase.stop()
            _uiState.update { it.copy(isRecording = false, filePath = path) }
        }
    }

    fun reset() {
        _uiState.value = PracticeUiState()
    }

    fun submitPracticeMock(shouldFail: Boolean = false) {
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isRecording = false,
                    filePath = "",
                    UploadState.Uploading(0)
                )
            }
            for (progress in 1..100) {
                delay(30)
                _uiState.update {
                    it.copy(
                        isRecording = false,
                        filePath = "",
                        UploadState.Uploading(progress)
                    )
                }
            }
            _uiState.update {
                it.copy(
                    isRecording = false, filePath = "", if (shouldFail) {
                        UploadState.Failure("Network error")
                    } else {
                        UploadState.Success
                    }
                )
            }
        }
    }

    fun resetUpload() {
        _uiState.update {
            it.copy(
                isRecording = false,
                filePath = "",
                UploadState.Idle
            )
        }
    }
}
