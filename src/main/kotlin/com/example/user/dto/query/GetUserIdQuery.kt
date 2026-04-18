package com.example.user.dto.query

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
data class GetUserIdQuery(
    @SerialName("getUserId")
    val getUserId: String
)
