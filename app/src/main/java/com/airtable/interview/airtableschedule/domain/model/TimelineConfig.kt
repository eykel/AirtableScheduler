package com.airtable.interview.airtableschedule.domain.model

import androidx.compose.ui.unit.Dp

data class TimelineConfig(
    val pixelPerDay: Float,
    val totalWidth: Dp,
    val laneHeight: Dp,
    val eventMinWidth: Dp
)