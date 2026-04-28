package com.example.maktaba.data.di

import com.example.maktaba.data.repository.BookRepository
import com.example.maktaba.data.repository.BookRepositoryImpl
import com.example.maktaba.data.repository.CategoryRepository
import com.example.maktaba.data.repository.CategoryRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DataModule {

    @Provides
    @Singleton
    fun provideCategoryRepository(
        categoryRepositoryImpl: CategoryRepositoryImpl
    ): CategoryRepository {
        return categoryRepositoryImpl
    }

    @Provides
    @Singleton
    fun provideBookRepository(
        bookRepositoryImpl: BookRepositoryImpl
    ): BookRepository {
        return bookRepositoryImpl
    }
}
