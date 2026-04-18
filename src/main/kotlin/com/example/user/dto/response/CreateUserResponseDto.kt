package com.example.user.dto.response

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
data class CreateUserResponseDto(
    @SerialName("messageType")
    val messageType: String,
    @SerialName("createUser")
    val createUser: UserResponseDto
)
