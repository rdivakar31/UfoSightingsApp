package com.riya.ufosightingsapp.domain.model

import java.time.LocalDateTime
import java.util.*

enum class SightingType {
    Blob, LampShade
}

data class UfoSighting(
    val id: String = UUID.randomUUID().toString(),
    val dateTime: LocalDateTime,
    val type: SightingType,
    val speedKnots: Int
)