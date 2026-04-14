package com.khan366kos.task.transport

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
enum class TaskStatus {
    @SerialName("PENDING")
    PENDING,

    @SerialName("IN_PROGRESS")
    IN_PROGRESS,

    @SerialName("DONE")
    DONE,

    @SerialName("CANCELLED")
    CANCELLED
}