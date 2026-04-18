package com.example.user.dto.command

import com.example.user.dto.updatable.UpdatableUser
import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
data class UpdateUserCommand(
    @SerialName("updateUser")
    val updateUser: UpdatableUser
)
