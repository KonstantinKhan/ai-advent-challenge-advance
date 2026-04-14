package com.khan366kos.task.transport.commands

import com.khan366kos.task.transport.objects.UpdatableTask
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UpdateTaskCommand(
    @SerialName("updateTask")
    val updateTask: UpdatableTask
)