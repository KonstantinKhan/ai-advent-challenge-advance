package com.example.user.dto.creatable

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
data class CreatableUser(
    @SerialName("name")
    val name: String,
    @SerialName("age")
    val age: Int
)
