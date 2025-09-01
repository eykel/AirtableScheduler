package com.airtable.interview.airtableschedule.ui.timeline.components

import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.SimpleDateFormat
import java.util.Date

// Composable for timeline header showing date range and ticks
@Composable
fun TimelineHeader(
    dateRange: Pair<Long, Long>,
    timelineWidth: Dp,
    scrollState: ScrollState,
    modifier: Modifier = Modifier
) {
    val startDate = Date(dateRange.first)
    val endDate = Date(dateRange.second)
    val daysBetween = ((dateRange.second - dateRange.first) / (24 * 60 * 60 * 1000)).toInt() + 1

    Column(modifier = modifier) {
        // Main timeline title showing start and end dates
        Text(
            text = "Timeline: ${SimpleDateFormat("MMM dd").format(startDate)} - ${SimpleDateFormat("MMM dd, yyyy").format(endDate)}",
            modifier = Modifier.padding(bottom = 8.dp),
            fontWeight = FontWeight.Bold
        )

        // Date ticks row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(32.dp)
                .horizontalScroll(scrollState)
                .background(Color.LightGray.copy(alpha = 0.2f)),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            val tickSpacing = maxOf(1, daysBetween / 10) // roughly 10 ticks
            for (i in 0 until daysBetween step tickSpacing) {
                val currentDate = Date(dateRange.first + i * 24 * 60 * 60 * 1000L)
                Box(
                    modifier = Modifier
                        .width((timelineWidth / daysBetween * tickSpacing).value.dp)
                        .fillMaxHeight()
                ) {
                    Text(
                        text = SimpleDateFormat("MMM dd").format(currentDate),
                        fontSize = 10.sp,
                        modifier = Modifier.align(Alignment.CenterStart)
                    )
                }
            }
        }
    }
}
