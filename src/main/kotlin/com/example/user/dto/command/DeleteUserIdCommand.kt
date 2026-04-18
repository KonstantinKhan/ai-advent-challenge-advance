package com.example.user.dto.command

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
data class DeleteUserIdCommand(
    @SerialName("deleteUserId")
    val deleteUserId: String
)
