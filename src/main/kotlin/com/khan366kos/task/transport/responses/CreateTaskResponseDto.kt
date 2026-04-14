package com.khan366kos.task.transport.responses

import com.khan366kos.task.transport.objects.TaskResponseDto
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CreateTaskResponseDto(
    @SerialName("messageType")
    val messageType: String,
    @SerialName("createdTask")
    val createdTask: TaskResponseDto
)