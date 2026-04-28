package com.example.maktaba.domain.usecase

import com.example.maktaba.data.model.Category
import com.example.maktaba.data.repository.CategoryRepository

class GetCategoriesUseCase(
    private val categoryRepository: CategoryRepository
) {
    operator fun invoke(): List<Category> {
        return categoryRepository.getAllCategories()
    }
}
