package com.khan366kos.task.transport.commands

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class DeleteTaskCommand(
    @SerialName("deleteTaskId")
    val deleteTaskId: String
)