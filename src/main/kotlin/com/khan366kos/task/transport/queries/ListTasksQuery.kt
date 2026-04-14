package com.khan366kos.task.transport.queries

import com.khan366kos.task.transport.enums.TaskPriority
import com.khan366kos.task.transport.enums.TaskStatus
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ListTasksQuery(
    @SerialName("getTaskIds")
    val getTaskIds: List<String>? = null,
    @SerialName("status")
    val status: TaskStatus? = null,
    @SerialName("priority")
    val priority: TaskPriority? = null,
    @SerialName("page")
    val page: Int = 1,
    @SerialName("pageSize")
    val pageSize: Int = 20
)