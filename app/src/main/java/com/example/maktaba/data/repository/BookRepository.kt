package com.example.maktaba.data.repository

import com.example.maktaba.data.model.Book

/**
 * Repository for managing book data
 * This follows the Repository pattern to abstract data sources
 */
interface BookRepository {

    fun getAllBooks(): List<Book>

    fun getBookByIsbn(isbn: String): Book?

    fun getLongBooks(): List<Book>
}
