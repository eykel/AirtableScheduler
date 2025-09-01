package com.airtable.interview.airtableschedule.ui.timeline.components

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.airtable.interview.airtableschedule.domain.model.PositionedEvent
import com.airtable.interview.airtableschedule.domain.model.Event
import com.airtable.interview.airtableschedule.utils.getEventColor
import java.text.SimpleDateFormat

// Composable representing a single event in the timeline
@Composable
fun TimelineEvent(
    positionedEvent: PositionedEvent,
    timelineWidth: Dp,
    modifier: Modifier = Modifier,
    onEventEdit: (Event) -> Unit
) {
    // Step 1: Track if edit dialog should be shown
    var showDialog by remember { mutableStateOf(false) }

    // Step 2: Animate horizontal position based on event offset
    val startOffset by animateDpAsState(
        targetValue = (positionedEvent.startOffset * timelineWidth.value).dp
    )

    // Step 3: Animate width of the event (minimum 60.dp for visibility)
    val eventWidth by animateDpAsState(
        targetValue = maxOf(60f, positionedEvent.width * timelineWidth.value).dp
    )

    Box(
        modifier = modifier
            .offset(x = startOffset) // position event horizontally
            .width(eventWidth)       // width proportional to duration
            .height(40.dp)
            .shadow(4.dp, RoundedCornerShape(12.dp)) // subtle shadow for depth
            .background(
                brush = Brush.horizontalGradient(
                    colors = listOf(
                        getEventColor(positionedEvent.lane).copy(alpha = 0.7f),
                        getEventColor(positionedEvent.lane)
                    )
                ),
                shape = RoundedCornerShape(12.dp)
            )
            .clickable { showDialog = true } // open edit dialog on click
            .padding(horizontal = 8.dp, vertical = 6.dp)
    ) {
        // Step 4: Display event title and start date
        Column(
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxSize()
        ) {
            Text(
                text = positionedEvent.event.name,
                color = Color.White,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = SimpleDateFormat("MMM dd").format(positionedEvent.event.startDate),
                color = Color.White.copy(alpha = 0.9f),
                fontSize = 10.sp
            )
        }
    }

    // Step 5: Show edit dialog if clicked
    if (showDialog) {
        EditEventDialog(
            event = positionedEvent.event,
            onDismiss = { showDialog = false },
            onSave = { updatedEvent ->
                onEventEdit(updatedEvent) // update event callback
                showDialog = false
            }
        )
    }
}