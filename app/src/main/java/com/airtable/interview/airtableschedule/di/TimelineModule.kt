package com.airtable.interview.airtableschedule.di

import com.airtable.interview.airtableschedule.data.repository.EventDataRepository
import com.airtable.interview.airtableschedule.data.repository.EventDataRepositoryImpl
import com.airtable.interview.airtableschedule.ui.timeline.viewmodel.TimelineViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val timelineModule = module {
    viewModel { TimelineViewModel(get()) }
    single<EventDataRepository> { EventDataRepositoryImpl() }
}