package com.khan366kos.task.transport

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class TaskResponse(
    @SerialName("id")
    val id: String,
    @SerialName("title")
    val title: String,
    @SerialName("description")
    val description: String? = null,
    @SerialName("status")
    val status: TaskStatus,
    @SerialName("priority")
    val priority: TaskPriority
)