package com.airtable.interview.airtableschedule.ui.timeline.components

import com.airtable.interview.airtableschedule.domain.model.Event
import com.airtable.interview.airtableschedule.domain.model.PositionedEvent

/**
 * UI state for the timeline screen.
 */
sealed class TimelineState {
    data class Success(
        val events: List<Event>,
        val dateRange: Pair<Long, Long>,
        val lanes: List<List<PositionedEvent>>,
        val zoomLevel: Float = 1f
    ) : TimelineState()

    object Loading : TimelineState()
    data class Error(val message: String) : TimelineState()
}

