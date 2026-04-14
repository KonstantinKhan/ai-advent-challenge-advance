package com.khan366kos.task.transport.commands

import com.khan366kos.task.transport.objects.CreatableTask
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CreateTaskCommand(
    @SerialName("createTask")
    val createTask: CreatableTask
)