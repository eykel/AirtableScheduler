# Airtable timeline assignment

## Expected implementation time:

4 hours

## High level objective:

Design and implement an app for visualizing events on a timeline.

---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
## Project Overview

- The timeline app displays a number of events, each with at least three main pieces of information: name, start date, and end date. 
Event dates may overlap, and the size of each event on the timeline is proportional to its duration in days.

- Events are arranged in compact, space-efficient lanes. If Event A ends before Event B starts, both events share the same lane.
The timeline is fully responsive, scrollable horizontally, and displays multiple lanes to accommodate overlapping events.

## Key Features Implemented

- Refactored folder structure for better project organization.
- Enhanced ViewModel with dedicated scope and improved state management for cleaner communication with the UI.
 -Improved lane calculation algorithm for more accurate event placement.
- Horizontal multi-lane timeline visualization for better clarity (previously only vertical).
- Quick implementation of Koin for dependency injection.
- Event editing capability for quick updates.
- Clean, simple, and maintainable UI design.

## Implementation Details

- The app uses Kotlin with Jetpack Compose.
- Date objects are used for event start and end dates; time of day and time zones are not considered.
- Lane assignment ensures events do not overlap visually, and the width of events is proportional to their duration.
- The UI is lightweight, with minimalistic design and gradient-based visual distinction for events.

## Design Decisions

- Focused on a simple and clean interface that requires minimal maintenance.
- Prioritized readability and maintainability of code, keeping composables modular and reusable.
- Used horizontal scrolling and compact lanes to improve the user experience.
- Implemented animation for event offsets and width changes to create a smooth and visually appealing timeline.

## Improvements / Stretch Goals

- Event editing (implemented as the simplest and fastest enhancement).
- Zoom in/out functionality for the timeline (not implemented due to time constraints).
- Drag-and-drop to adjust event start/end dates (not implemented due to time constraints).
- Additional polish and enhancements, including color themes, filters, or categories (not implemented due to time constraints).

## Notes on Unimplemented Enhancements Due to Time

- Separation of repository interface and implementation.
- Creation of dedicated service and domain layers.
- Mapper objects to convert domain objects into repository entities.
- Unit tests for critical parts like lane calculation.
- Additional modularization for larger-scale maintainability.

## Tools and Technologies

- Kotlin + Jetpack Compose
- Koin for dependency injection
- Java 17
- Android Studio Meerkat | 2024.3.1 Patch 1

## Time Spent

- Approximately 3 hours and 50 minutes.

## Testing Strategy

- If more time was available, unit testing would be implemented using JUnit and MockK.
- Focused testing would cover the lane calculation algorithm, as it is the most complex and critical part of the app.

## How to Build and Run

- Open the project in Android Studio Meerkat | 2024.3.1 Patch 1.
- Ensure your environment is set to Java 17.
- Build and run the app on an Android emulator or device.
- The timeline will display the events with editable interaction.

## Summary

- This project delivers a clean, maintainable, and functional timeline visualization app. It prioritizes a clear UI, proper event lane allocation, and smooth interactions.
The architecture is modular and ready for additional features if more time were available.

---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
Include a README that covers:

- How long you spent on the assignment.
- What you like about your implementation.
- What you would change if you were going to do it again.
- How you made your design decisions. For example, if you looked at other timelines for inspiration, please note that.
- How you would test this if you had more time.
- Any special instructions on how to build/run your app.

What we're looking for:

- Clean, readable, maintainable code.
- A sensible user experience and design for the final product.
