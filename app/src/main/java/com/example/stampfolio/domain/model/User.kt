package com.example.stampfolio.domain.model

data class User(
    val id: Long = 0L,
    val fullName: String,
    val username: String,
    val email: String,
    val password: String,
    val countryOfOrigin: String,
    val createdAt: Long = System.currentTimeMillis()
)
