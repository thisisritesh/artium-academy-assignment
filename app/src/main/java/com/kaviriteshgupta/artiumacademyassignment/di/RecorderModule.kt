package com.kaviriteshgupta.artiumacademyassignment.di

import com.kaviriteshgupta.artiumacademyassignment.data.recorder.AudioRecorderImpl
import com.kaviriteshgupta.artiumacademyassignment.domain.recorder.AudioRecorder
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RecorderModule {

    @Binds
    @Singleton
    abstract fun bindAudioRecorder(
        impl: AudioRecorderImpl
    ): AudioRecorder
}