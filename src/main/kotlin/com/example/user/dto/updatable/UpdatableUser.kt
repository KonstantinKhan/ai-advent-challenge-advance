package com.example.user.dto.updatable

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
data class UpdatableUser(
    @SerialName("id")
    val id: String,
    @SerialName("name")
    val name: String? = null,
    @SerialName("age")
    val age: Int? = null
)
