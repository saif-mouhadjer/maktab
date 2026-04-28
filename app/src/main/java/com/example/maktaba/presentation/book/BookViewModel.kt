package com.example.maktaba.presentation.book

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.maktaba.data.model.Book
import com.example.maktaba.domain.usecase.AddBookUseCase
import com.example.maktaba.domain.usecase.GetBooksUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class BookViewModel @Inject constructor(
    private val getBooksUseCase: GetBooksUseCase,
    private val addBookUseCase: AddBookUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(BookUiState())
    val uiState: StateFlow<BookUiState> = _uiState.asStateFlow()

    private val _uiEvent = MutableSharedFlow<BookUiEvent>()
    val uiEvent: SharedFlow<BookUiEvent> = _uiEvent.asSharedFlow()

    private val allBooks = mutableListOf<Book>()

    init {
        loadBooks()
    }

    fun loadBooks() {
        viewModelScope.launch {
            _uiState.update {
                it.copy(isLoading = true, errorMessage = null)
            }

            getBooksUseCase()
                .catch { exception ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = exception.message ?: "Unknown error"
                        )
                    }
                    _uiEvent.emit(
                        BookUiEvent.ShowSnackbar(
                            exception.message ?: "Failed to load books"
                        )
                    )
                }
                .collect { bookList ->
                    allBooks.clear()
                    allBooks.addAll(bookList)

                    _uiState.update {
                        it.copy(
                            books = bookList,
                            isLoading = false,
                            errorMessage = null
                        )
                    }
                }
        }
    }

    fun onAction(action: BookUiAction) {
        when (action) {
            BookUiAction.RefreshBooks -> refreshBooks()

            BookUiAction.OnAddBookClick -> {
                _uiState.update {
                    it.copy(isAddingBook = true)
                }
            }

            BookUiAction.OnDismissAddBook -> {
                _uiState.update {
                    it.copy(isAddingBook = false)
                }
            }

            is BookUiAction.OnAddBookConfirm -> {
                addBook(
                    title = action.title,
                    isbn = action.isbn,
                    nbPages = action.nbPages
                )
            }
        }
    }

    private fun addBook(title: String, isbn: String, nbPages: Int) {
        viewModelScope.launch {
            if (title.isBlank() || isbn.isBlank() || nbPages <= 0) {
                _uiEvent.emit(
                    BookUiEvent.ShowSnackbar("Please enter valid book information")
                )
                return@launch
            }

            val newBook = Book(
                title = title,
                isbn = isbn,
                nbPages = nbPages
            )

            try {
                addBookUseCase(newBook)

                _uiState.update {
                    it.copy(isAddingBook = false)
                }

                _uiEvent.emit(
                    BookUiEvent.ShowSnackbar("Book added successfully")
                )
            } catch (e: Exception) {
                _uiEvent.emit(
                    BookUiEvent.ShowSnackbar(
                        e.message ?: "Failed to add book"
                    )
                )
            }
        }
    }

    fun refreshBooks() {
        loadBooks()
    }

    fun showLongBooks() {
        _uiState.update {
            it.copy(
                books = allBooks.filter { book -> book.nbPages > 400 }
            )
        }
    }

    fun showAllBooks() {
        _uiState.update {
            it.copy(books = allBooks.toList())
        }
    }

    fun getTotalPages(): Int {
        return _uiState.value.books.sumOf { it.nbPages }
    }
}