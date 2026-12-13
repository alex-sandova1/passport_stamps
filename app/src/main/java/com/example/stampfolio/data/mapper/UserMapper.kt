package com.example.stampfolio.data.mapper

import com.example.stampfolio.data.local.entity.UserEntity
import com.example.stampfolio.domain.model.User

fun UserEntity.toDomain(): User {
    return User(
        id = id,
        fullName = fullName,
        username = username,
        email = email,
        password = password,
        countryOfOrigin = countryOfOrigin,
        createdAt = createdAt
    )
}

fun User.toEntity(): UserEntity {
    return UserEntity(
        id = id,
        fullName = fullName,
        username = username,
        email = email,
        password = password,
        countryOfOrigin = countryOfOrigin,
        createdAt = createdAt
    )
}
