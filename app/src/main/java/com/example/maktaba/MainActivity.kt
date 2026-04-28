package com.example.maktaba

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.maktaba.data.repository.BookRepositoryImpl
import com.example.maktaba.data.repository.CategoryRepositoryImpl
import com.example.maktaba.domain.usecase.GetBooksUseCase
import com.example.maktaba.domain.usecase.GetCategoriesUseCase
import com.example.maktaba.presentation.screens.BookListScreen
import com.example.maktaba.presentation.screens.CategoryListView
import com.example.maktaba.presentation.theme.MaktabaTheme
import com.example.maktaba.presentation.viewmodel.BookViewModel
import com.example.maktaba.presentation.viewmodel.CategoryViewModel

/**
 * Main Activity - Entry point of the application
 * Sets up the MVVM architecture and displays the BookListScreen
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        // Manual Dependency Injection (Simple approach for learning)
        // In a real app, you would use Hilt or Koin for DI
        val bookRepository = BookRepositoryImpl()
        val getBooksUseCase = GetBooksUseCase(bookRepository)
        val bookViewModel = BookViewModel(getBooksUseCase)

        val categoryRepository = CategoryRepositoryImpl()
        val getCategoriesUseCase = GetCategoriesUseCase(categoryRepository)
        val categoryViewModel = CategoryViewModel(getCategoriesUseCase)
        
        setContent {
            MaktabaTheme {
                var showCategories by remember { mutableStateOf(false) }

                if (showCategories) {
                    CategoryListView(
                        viewModel = categoryViewModel,
                        onBackClick = { showCategories = false }
                    )
                } else {
                    BookListScreen(
                        viewModel = bookViewModel,
                        onShowCategoriesClick = { showCategories = true }
                    )
                }
            }
        }
    }
}