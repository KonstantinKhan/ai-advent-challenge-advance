package com.khan366kos.task.transport.objects

import com.khan366kos.task.transport.enums.TaskPriority
import com.khan366kos.task.transport.enums.TaskStatus
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class TaskResponseDto(
    @SerialName("id")
    val id: String,
    @SerialName("title")
    val title: String,
    @SerialName("description")
    val description: String,
    @SerialName("status")
    val status: TaskStatus,
    @SerialName("priority")
    val priority: TaskPriority
)