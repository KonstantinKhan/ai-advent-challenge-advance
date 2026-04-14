package com.khan366kos.task.transport.responses

import com.khan366kos.task.transport.objects.TaskResponseDto
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ReadTaskResponseDto(
    @SerialName("messageType")
    val messageType: String,
    @SerialName("readTask")
    val readTask: TaskResponseDto
)