package com.example.user.dto.command

import com.example.user.dto.creatable.CreatableUser
import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
data class CreateUserCommand(
    @SerialName("createUser")
    val createUser: CreatableUser
)
