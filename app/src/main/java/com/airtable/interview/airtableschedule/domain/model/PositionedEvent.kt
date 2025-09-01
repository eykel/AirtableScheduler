package com.airtable.interview.airtableschedule.domain.model

import com.airtable.interview.airtableschedule.domain.model.Event

data class PositionedEvent(
    val event: Event,
    val lane: Int,
    val startOffset: Float, // 0.0 to 1.0
    val width: Float,       // 0.0 to 1.0
    val daysDuration: Int
)