package com.airtable.interview.airtableschedule.ui.timeline.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.airtable.interview.airtableschedule.domain.model.PositionedEvent
import com.airtable.interview.airtableschedule.domain.model.Event
import kotlin.collections.forEach

// Composable to display one lane of events
@Composable
fun TimelineLane(
    laneEvents: List<PositionedEvent>,
    laneIndex: Int,
    timelineWidth: Dp,
    modifier: Modifier = Modifier,
    onEventEdit: (Event) -> Unit
) {
    val laneHeight = 90.dp // vertical spacing for lane

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(laneHeight)
            .background(
                if (laneIndex % 2 == 0) Color.White
                else Color.LightGray.copy(alpha = 0.05f) // subtle alternate background
            )
    ) {
        // Thin center line for reference
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(Color.Gray.copy(alpha = 0.2f))
                .align(Alignment.CenterStart)
        )

        // Draw events within lane
        laneEvents.forEach { positionedEvent ->
            TimelineEvent(
                positionedEvent = positionedEvent,
                timelineWidth = timelineWidth,
                modifier = Modifier.align(Alignment.CenterStart),
                onEventEdit = onEventEdit
            )
        }
    }
}