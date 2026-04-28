package com.example.maktaba.domain.di

import com.example.maktaba.data.repository.BookRepository
import com.example.maktaba.data.repository.CategoryRepository
import com.example.maktaba.domain.usecase.AddBookUseCase
import com.example.maktaba.domain.usecase.GetBooksUseCase
import com.example.maktaba.domain.usecase.GetCategoriesUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DomainModule {

    @Provides
    @Singleton
    fun provideGetCategoriesUseCase(
        categoryRepository: CategoryRepository
    ): GetCategoriesUseCase {
        return GetCategoriesUseCase(categoryRepository)
    }

    @Provides
    @Singleton
    fun provideGetBooksUseCase(
        bookRepository: BookRepository
    ): GetBooksUseCase {
        return GetBooksUseCase(bookRepository)
    }

    @Provides
    @Singleton
    fun provideAddBookUseCase(
        bookRepository: BookRepository
    ): AddBookUseCase {
        return AddBookUseCase(bookRepository)
    }
}
