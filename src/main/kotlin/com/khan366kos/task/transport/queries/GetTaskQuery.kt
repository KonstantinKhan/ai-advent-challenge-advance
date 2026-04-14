package com.khan366kos.task.transport.queries

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class GetTaskQuery(
    @SerialName("getTaskId")
    val getTaskId: String
)