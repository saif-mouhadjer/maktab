package com.example.maktaba

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import dagger.hilt.android.AndroidEntryPoint
import com.example.maktaba.presentation.book.BookListView
import com.example.maktaba.presentation.category.CategoryListView
import com.example.maktaba.presentation.theme.MaktabaTheme

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            MaktabaTheme {
                var showCategories by remember { mutableStateOf(false) }

                if (showCategories) {
                    CategoryListView(
                        onBackClick = { showCategories = false }
                    )
                } else {
                    BookListView(
                        onCategoriesClick = { showCategories = true }
                    )
                }
            }
        }
    }
}