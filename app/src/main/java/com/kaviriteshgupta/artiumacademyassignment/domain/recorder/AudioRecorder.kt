package com.kaviriteshgupta.artiumacademyassignment.domain.recorder

interface AudioRecorder {
    fun startRecording(): String
    fun stopRecording(): String
}