package com.airtable.interview.airtableschedule.utils

import com.airtable.interview.airtableschedule.domain.model.PositionedEvent
import com.airtable.interview.airtableschedule.domain.model.Event

// LaneCalculator is responsible for assigning events to lanes in the timeline.
// The goal is to avoid overlapping events in the same lane while keeping the timeline compact.
object LaneCalculator {

    // Assign events to lanes given a list of events and the timeline date range
    fun assignEventsToLanes(events: List<Event>, dateRange: Pair<Long, Long>): List<List<PositionedEvent>> {
        // Step 1: Sort events by start date to place them sequentially
        val sortedEvents = events.sortedBy { it.startDate.time }

        // Step 2: Prepare lanes list, each lane is a mutable list of PositionedEvent
        val lanes = mutableListOf<MutableList<PositionedEvent>>()

        // Step 3: Calculate total duration of timeline (in milliseconds) for proportional width calculation
        val totalDuration = maxOf(1L, dateRange.second - dateRange.first).toFloat()
        val dayInMillis = 24 * 60 * 60 * 1000L // 1 day in milliseconds

        sortedEvents.forEach { event ->
            // Step 4: Calculate normalized horizontal offset (0f..1f) of the event relative to timeline start
            val eventStart = event.startDate.time
            val eventOffset = ((eventStart - dateRange.first) / totalDuration).coerceIn(0f, 1f)

            // Step 5: Calculate event duration in days
            val eventDuration = calculateEventDuration(event, dayInMillis)

            // Step 6: Calculate width of the event relative to the timeline (proportional to duration)
            val eventWidth = (eventDuration * dayInMillis) / totalDuration

            // Step 7: Find the first lane where the event does not overlap with existing events
            val assignedLane = findSuitableLane(lanes, eventOffset, eventWidth)

            // Step 8: If no lane available, create a new lane
            if (assignedLane == lanes.size) {
                lanes.add(mutableListOf())
            }

            // Step 9: Add the event as PositionedEvent in the lane with calculated offset and width
            lanes[assignedLane].add(
                PositionedEvent(
                    event = event,
                    lane = assignedLane,
                    startOffset = eventOffset,
                    width = eventWidth.coerceIn(0.01f, 1f), // ensure minimum width for visibility
                    daysDuration = eventDuration.toInt()
                )
            )
        }

        // Step 10: Return all lanes with positioned events
        return lanes
    }

    // Calculate event duration in days (minimum 1 day)
    private fun calculateEventDuration(event: Event, dayInMillis: Long): Float {
        return if (event.endDate != null && event.endDate.time > event.startDate.time) {
            ((event.endDate.time - event.startDate.time) / dayInMillis.toFloat()).coerceAtLeast(1f)
        } else {
            1f // Default to 1 day if endDate is null or invalid
        }
    }

    // Find the first lane where the event can be placed without overlapping
    private fun findSuitableLane(
        lanes: List<List<PositionedEvent>>,
        eventOffset: Float,
        eventWidth: Float
    ): Int {
        // Iterate through lanes to find a lane where the event fits
        lanes.forEachIndexed { index, laneEvents ->
            val canPlace = laneEvents.all { existingEvent ->
                // Event can be placed if it starts after the previous event ends
                // or ends before an existing event starts
                val existingEnd = existingEvent.startOffset + existingEvent.width
                eventOffset >= existingEnd || (eventOffset + eventWidth) <= existingEvent.startOffset
            }
            if (canPlace) return index
        }
        // If no existing lane fits, return index for a new lane
        return lanes.size
    }
}