package com.example.maktaba.data.repository

import com.example.maktaba.data.model.Book
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import javax.inject.Inject

class BookRepositoryImpl @Inject constructor() : BookRepository {

    private val booksList = mutableListOf(
        Book(isbn = "978-0-13-468599-1", title = "Clean Code", nbPages = 464),
        Book(isbn = "978-0-13-211917-7", title = "The Pragmatic Programmer", nbPages = 352),
        Book(isbn = "978-0-20-171594-1", title = "Design Patterns", nbPages = 334),
        Book(isbn = "978-0-13-306526-8", title = "Refactoring", nbPages = 464),
        Book(isbn = "978-0-59-600712-6", title = "Head First Design Patterns", nbPages = 638),
        Book(isbn = "978-0-262-03384-8", title = "Introduction to Algorithms", nbPages = 1312),
        Book(isbn = "978-0-20-179120-4", title = "Effective Java", nbPages = 416),
        Book(isbn = "978-1-491-92728-1", title = "Kotlin in Action", nbPages = 360),
        Book(isbn = "978-0-13-449416-6", title = "Clean Architecture", nbPages = 432),
        Book(isbn = "978-0-07-802215-9", title = "Database System Concepts", nbPages = 1376)
    )

    private val booksFlow = MutableSharedFlow<List<Book>>(replay = 1)

    init {
        booksFlow.tryEmit(booksList.toList())
    }

    override fun getAllBooks(): Flow<List<Book>> {
        return booksFlow.asSharedFlow()
    }

    override fun getBookByIsbn(isbn: String): Book? {
        return booksList.find { it.isbn == isbn }
    }

    override fun getLongBooks(): List<Book> {
        return booksList.filter { it.nbPages > 400 }
    }

    override suspend fun addBook(book: Book) {
        booksList.add(book)
        booksFlow.emit(booksList.toList())
    }
}