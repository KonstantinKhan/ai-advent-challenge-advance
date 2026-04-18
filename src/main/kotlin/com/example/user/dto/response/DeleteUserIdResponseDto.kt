package com.example.user.dto.response

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
data class DeleteUserIdResponseDto(
    @SerialName("messageType")
    val messageType: String,
    @SerialName("deleteUser")
    val deleteUser: UserResponseDto
)
