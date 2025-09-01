package com.airtable.interview.airtableschedule.ui.timeline

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import com.airtable.interview.airtableschedule.domain.model.PositionedEvent
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.airtable.interview.airtableschedule.domain.model.Event
import com.airtable.interview.airtableschedule.ui.timeline.components.TimelineAction
import com.airtable.interview.airtableschedule.ui.timeline.components.TimelineError
import com.airtable.interview.airtableschedule.ui.timeline.components.TimelineState
import com.airtable.interview.airtableschedule.ui.timeline.viewmodel.TimelineViewModel
import com.airtable.interview.airtableschedule.ui.timeline.components.TimelineHeader
import com.airtable.interview.airtableschedule.ui.timeline.components.TimelineLane
import com.airtable.interview.airtableschedule.ui.timeline.components.TimelineLoading
import org.koin.androidx.compose.koinViewModel

/**
 * A screen that displays a timeline of events.
 */
// Screen composable handling timeline states: Loading, Error, Success
@Composable
fun TimelineScreen(
    modifier: Modifier = Modifier,
    viewModel: TimelineViewModel = koinViewModel(),
) {
    val state = viewModel.state.collectAsState().value

    when (state) {
        is TimelineState.Loading -> TimelineLoading(modifier) // show loading UI
        is TimelineState.Error -> TimelineError(
            message = state.message,
            modifier = modifier,
            onRetry = { viewModel.onAction(TimelineAction.Refresh) } // retry button
        )
        is TimelineState.Success -> {
            TimelineContent(
                events = state.events,
                dateRange = state.dateRange.first to state.dateRange.second,
                lanes = state.lanes.toList(),
                onEventEdit = { viewModel::updateEvent } // update event callback
            )
        }
    }
}

/**
 * A view that displays a list of events in swimlanes format.
 * TODO: Replace the exiting list with Swimlanes
 *
 * @param events The list of events to display.
 */
// Main content of the timeline showing all lanes
@Composable
private fun TimelineContent(
    events: List<Event>,
    dateRange: Pair<Long, Long>,
    lanes: List<List<PositionedEvent>>,
    modifier: Modifier = Modifier,
    onEventEdit: (Event) -> Unit
) {
    val scrollState = rememberScrollState()
    val timelineWidth = 2000.dp // fixed timeline width

    Column(modifier = modifier.fillMaxSize()) {
        // Timeline header
        TimelineHeader(
            dateRange = dateRange,
            timelineWidth = timelineWidth,
            scrollState = scrollState
        )

        // Timeline lanes in horizontal scroll
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .horizontalScroll(scrollState)
        ) {
            Column(modifier = Modifier.width(timelineWidth)) {
                lanes.forEachIndexed { laneIndex, laneEvents ->
                    TimelineLane(
                        laneEvents = laneEvents,
                        laneIndex = laneIndex,
                        timelineWidth = timelineWidth,
                        onEventEdit = onEventEdit
                    )
                }
            }
        }
    }
}
