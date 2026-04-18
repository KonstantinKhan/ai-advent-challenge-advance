package com.example.user.dto.response

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
data class ReadUserResponseDto(
    @SerialName("messageType")
    val messageType: String,
    @SerialName("readUser")
    val readUser: UserResponseDto
)
