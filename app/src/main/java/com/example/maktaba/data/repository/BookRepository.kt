package com.example.maktaba.data.repository

import com.example.maktaba.data.model.Book
import kotlinx.coroutines.flow.Flow

/**
 * Repository for managing book data
 * This follows the Repository pattern to abstract data sources
 */
interface BookRepository {

    fun getAllBooks(): Flow<List<Book>>

    fun getBookByIsbn(isbn: String): Book?

    fun getLongBooks(): List<Book>

    suspend fun addBook(book: Book)
}
