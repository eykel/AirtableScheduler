package com.airtable.interview.airtableschedule.utils

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import com.airtable.interview.airtableschedule.domain.model.PositionedEvent
import java.util.Date


fun getEventColor(laneIndex: Int): Color {
    val colors = listOf(
        Color(0xFF4285F4), // Blue
        Color(0xFF34A853), // Green
        Color(0xFFFBBC05), // Yellow
        Color(0xFFEA4335), // Red
        Color(0xFF9C27B0), // Purple
        Color(0xFF00BCD4)  // Cyan
    )
    return colors[laneIndex % colors.size]
}
