package com.kaviriteshgupta.artiumacademyassignment.domain.usecase

import com.kaviriteshgupta.artiumacademyassignment.domain.model.Lesson
import com.kaviriteshgupta.artiumacademyassignment.domain.recorder.AudioRecorder
import javax.inject.Inject

class RecordAudioUseCase @Inject constructor(private val audioRecorder: AudioRecorder) {
    fun start(): String {
        return audioRecorder.startRecording()
    }

    fun stop(): String {
        return audioRecorder.stopRecording()
    }
}