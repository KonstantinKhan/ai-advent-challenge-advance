package com.example.user.dto.query

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
data class ListUsersQuery(
    @SerialName("getUserId")
    val getUserId: List<String>? = null,
    @SerialName("name")
    val name: String? = null,
    @SerialName("age")
    val age: Int? = null,
    @SerialName("page")
    val page: Int = 1,
    @SerialName("pageSize")
    val pageSize: Int = 20
)
