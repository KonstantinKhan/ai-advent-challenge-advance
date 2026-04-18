package com.example.user.dto.response

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
data class ListUsersResponseDto(
    @SerialName("messageType")
    val messageType: String,
    @SerialName("users")
    val users: List<UserResponseDto>
)
