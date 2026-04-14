package com.khan366kos.task.transport.objects

import com.khan366kos.task.transport.enums.TaskPriority
import com.khan366kos.task.transport.enums.TaskStatus
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UpdatableTask(
    @SerialName("id")
    val id: String,
    @SerialName("title")
    val title: String? = null,
    @SerialName("description")
    val description: String? = null,
    @SerialName("status")
    val status: TaskStatus? = null,
    @SerialName("priority")
    val priority: TaskPriority? = null
)