package com.airtable.interview.airtableschedule.ui.timeline.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.airtable.interview.airtableschedule.data.repository.EventDataRepository
import com.airtable.interview.airtableschedule.domain.model.Event
import com.airtable.interview.airtableschedule.ui.timeline.components.TimelineAction
import com.airtable.interview.airtableschedule.ui.timeline.components.TimelineState
import com.airtable.interview.airtableschedule.utils.DateUtils
import com.airtable.interview.airtableschedule.utils.LaneCalculator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.Date


/**
 * ViewModel responsible for managing the state of the timeline screen.
 */
// ViewModel managing timeline data and state
class TimelineViewModel(
    private val eventRepository: EventDataRepository
) : ViewModel() {

    private val _state = MutableStateFlow<TimelineState>(TimelineState.Loading)
    val state: StateFlow<TimelineState> = _state.asStateFlow()

    init {
        loadTimeline()
    }

    // Load timeline events from repository
    private fun loadTimeline() {
        viewModelScope.launch {
            _state.value = TimelineState.Loading
            eventRepository.getTimelineItems()
                .collect { events ->
                    if (events.isNotEmpty()) {
                        val dateRange = DateUtils.calculateDateRange(events)
                        val lanes = LaneCalculator.assignEventsToLanes(events, dateRange)
                        _state.value = TimelineState.Success(events, dateRange, lanes)
                    } else {
                        _state.value = TimelineState.Error("No events found")
                    }
                }
        }
    }

    fun onAction(action: TimelineAction) {
        when (action) {
            TimelineAction.Refresh -> loadTimeline()
        }
    }

    // Update an event and recalculate lanes
    fun updateEvent(updatedEvent: Event) {
        viewModelScope.launch {
            val currentState = _state.value
            if (currentState is TimelineState.Success) {
                val updatedEvents = currentState.events.map { event ->
                    if (event.id == updatedEvent.id) updatedEvent else event
                }
                val dateRange = DateUtils.calculateDateRange(updatedEvents)
                val lanes = LaneCalculator.assignEventsToLanes(updatedEvents, dateRange)
                _state.value = TimelineState.Success(updatedEvents, dateRange, lanes)
            }
        }
    }
}