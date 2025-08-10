package com.kaviriteshgupta.artiumacademyassignment.data.recorder

import android.content.Context
import android.media.MediaRecorder
import com.kaviriteshgupta.artiumacademyassignment.domain.recorder.AudioRecorder
import dagger.hilt.android.qualifiers.ApplicationContext
import java.io.File
import javax.inject.Inject

class AudioRecorderImpl @Inject constructor(
    @ApplicationContext private val context: Context
) : AudioRecorder {

    private var mediaRecorder: MediaRecorder? = null
    private var outputFilePath: String? = null

    override fun startRecording(): String {
        val file = File(context.cacheDir, "audio_${System.currentTimeMillis()}.mp3")
        outputFilePath = file.absolutePath

        mediaRecorder = MediaRecorder().apply {
            setAudioSource(MediaRecorder.AudioSource.MIC)
            setOutputFormat(MediaRecorder.OutputFormat.MPEG_4)
            setAudioEncoder(MediaRecorder.AudioEncoder.AAC)
            setOutputFile(file.absolutePath)
            prepare()
            start()
        }

        return outputFilePath!!
    }

    override fun stopRecording(): String {
        mediaRecorder?.apply {
            stop()
            release()
        }
        mediaRecorder = null
        return outputFilePath ?: ""
    }
}
