package com.example.maktaba.domain.usecase

import com.example.maktaba.data.model.Book
import com.example.maktaba.data.repository.BookRepository
import javax.inject.Inject

class AddBookUseCase @Inject constructor(
    private val bookRepository: BookRepository
) {
    suspend operator fun invoke(book: Book) {
        bookRepository.addBook(book)
    }
}