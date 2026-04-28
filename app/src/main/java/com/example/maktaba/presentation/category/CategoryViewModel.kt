package com.example.maktaba.presentation.category

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.maktaba.domain.usecase.GetCategoriesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class CategoryViewModel @Inject constructor(
    private val getCategoriesUseCase: GetCategoriesUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(CategoryUiState())
    val uiState: StateFlow<CategoryUiState> = _uiState.asStateFlow()

    private val _uiEvent = MutableSharedFlow<CategoryUiEvent>()
    val uiEvent: SharedFlow<CategoryUiEvent> = _uiEvent.asSharedFlow()

    init {
        loadCategories()
    }

    private fun loadCategories() {
        viewModelScope.launch {
            _uiState.update {
                it.copy(isLoading = true, errorMessage = null)
            }

            try {
                val categoryList = getCategoriesUseCase()

                _uiState.update {
                    it.copy(
                        categories = categoryList,
                        isLoading = false,
                        errorMessage = null
                    )
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = e.message ?: "Unknown error"
                    )
                }

                _uiEvent.emit(
                    CategoryUiEvent.ShowSnackbar(
                        e.message ?: "Failed to load categories"
                    )
                )
            }
        }
    }

    fun onAction(action: CategoryUiAction) {
        when (action) {
            CategoryUiAction.RefreshCategories -> refreshCategories()
            CategoryUiAction.OnBackClick -> {
                viewModelScope.launch {
                    _uiEvent.emit(CategoryUiEvent.NavigateBack)
                }
            }
        }
    }

    fun refreshCategories() {
        loadCategories()
    }
}