# UFO Sightings App

An Android application built with Kotlin and Jetpack Compose
for generating, displaying, and managing simulated UFO sightings.

The project demonstrates MVVM architecture, separation of
concerns, reactive UI state management, and the Repository
design pattern.

## Features

- Generate random UFO sightings.
- Display sightings in a dynamically updated list.
- Capture the current date and time for each sighting.
- Generate randomized speeds between 1 and 19 knots.
- Display different illustrations based on UFO type.
- Support bidirectional swipe-to-delete gestures.
- Remove individual sightings using a delete button.
- Manage application data through an in-memory repository.

## Technology Stack

| Component | Technology |
|-----------|------------|
| Language | Kotlin |
| UI Framework | Jetpack Compose |
| Design System | Material Design 3 |
| Architecture | MVVM |
| State Management | ViewModel, Compose State |
| Data Management | In-Memory Repository |
| Build System | Gradle Kotlin DSL |
| Unit Testing | JUnit |
| Android Testing | Espresso, Compose UI Test |

## Architecture

The application follows MVVM architecture with domain
and presentation layers inspired by Clean Architecture
principles.

### Domain Layer

Contains the application models, repository interfaces,
repository implementation, and individual use cases.

- `UfoSighting` — Represents a UFO sighting.
- `UfoRepository` — Defines data management operations.
- `InMemoryUfoRepository` — Manages sightings in memory.
- `AddUfoSightingUseCase` — Adds a new sighting.
- `GetUfoSightingsUseCase` — Retrieves existing sightings.
- `RemoveUfoSightingUseCase` — Removes a selected sighting.

### Presentation Layer

Manages UI rendering, user interactions, and application
state using Jetpack Compose and AndroidX ViewModel.

- `UfoListScreen` — Displays the sightings list.
- `UfoListItem` — Renders individual sighting details.
- `UfoListViewModel` — Handles UI state and user actions.
- `UfoListViewModelFactory` — Provides ViewModel dependencies.

## Project Structure

- `domain/model` — Data models
- `domain/repository` — Repository interface and implementation
- `domain/usecase` — Application use cases
- `presentation/screens` — Compose screens
- `presentation/ufolist` — ViewModel and UI components
- `presentation/ui/theme` — Application styling

## Technical Highlights

- Separation of UI and domain logic.
- Constructor-based dependency injection.
- Reactive state management using `mutableStateListOf`.
- Efficient list rendering using `LazyColumn`.
- Stable item identification using UUIDs.
- Reusable Jetpack Compose components.
- Gesture-based user interactions.

## Getting Started

### Prerequisites

- Android Studio
- Android SDK 35
- JDK 17
- Android device or emulator running API 26 or higher

### Installation

1. Clone the repository.

```bash
git clone https://github.com/rdivakar31/UfoSightingsApp.git
```

2. Open the project in Android Studio.
3. Sync the project with Gradle.
4. Select an emulator or connected Android device.
5. Run the application.

## Current Limitations

Sightings are stored in memory and are cleared when the
application process terminates.

## Future Enhancements

- Persistent local storage using Room Database.
- Search and filtering functionality.
- Sorting by date, speed, and sighting type.
- Location-based sightings using map integration.
- Expanded unit and UI test coverage.

## Author

Riya Divakaran

[GitHub Profile](https://github.com/rdivakar31)