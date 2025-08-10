package com.kaviriteshgupta.artiumacademyassignment.di

import com.kaviriteshgupta.artiumacademyassignment.data.repository.LessonRepositoryImpl
import com.kaviriteshgupta.artiumacademyassignment.domain.repository.LessonRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class LessonModule {

    @Binds
    @Singleton
    abstract fun bindLessonRepository(
        impl: LessonRepositoryImpl
    ): LessonRepository
}
