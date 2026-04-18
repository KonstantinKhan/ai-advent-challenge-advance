package com.example.user.dto.response

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
data class UpdateUserResponseDto(
    @SerialName("messageType")
    val messageType: String,
    @SerialName("updateUser")
    val updateUser: UserResponseDto
)
