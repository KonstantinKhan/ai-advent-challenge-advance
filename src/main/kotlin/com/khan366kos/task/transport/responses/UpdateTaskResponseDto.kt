package com.khan366kos.task.transport.responses

import com.khan366kos.task.transport.objects.TaskResponseDto
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UpdateTaskResponseDto(
    @SerialName("messageType")
    val messageType: String,
    @SerialName("updatedTask")
    val updatedTask: TaskResponseDto
)