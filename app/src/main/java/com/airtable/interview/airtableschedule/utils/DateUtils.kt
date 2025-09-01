package com.airtable.interview.airtableschedule.utils

import com.airtable.interview.airtableschedule.domain.model.Event


// DateUtils helps calculate date range of events
object DateUtils {
    fun calculateDateRange(events: List<Event>): Pair<Long, Long> {
        if (events.isEmpty()) return Pair(0L, 0L)
        return Pair(
            events.minOf { it.startDate.time }, // earliest start date
            events.maxOf { it.startDate.time }  // latest start date
        )
    }
}
