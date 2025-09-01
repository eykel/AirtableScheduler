package com.airtable.interview.airtableschedule.ui.timeline.components


sealed interface TimelineAction {
    object Refresh : TimelineAction
}