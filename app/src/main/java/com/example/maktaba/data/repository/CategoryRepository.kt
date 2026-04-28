package com.example.maktaba.data.repository

import com.example.maktaba.data.model.Category

interface CategoryRepository {
    
    fun getAllCategories(): List<Category>
    
    fun getCategoryById(id: String): Category?
}
