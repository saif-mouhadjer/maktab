package com.example.maktaba.presentation.category

import com.example.maktaba.data.model.Category


data class CategoryUiState(
    val categories: List<Category> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)
