package com.example.receitas

data class Receita(
    val title: String,
    val time: String,
    val difficulty: String,
    val rating: String,
    val imageRes: Int,
    val category: String,
    val ingredientes: List<String>,
    val preparo: List<String>
)