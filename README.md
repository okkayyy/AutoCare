# AutoCare

AutoCare is an Android application project developed in Kotlin and Jetpack Compose. Its goal is to help vehicle owners manage vehicle information, service history, mileage, maintenance reminders and ownership costs.

> **Project status:** work in progress. The current prototype supports local vehicle storage with Room and adding vehicles through a validated form. Other planned modules are not implemented yet.

## Technology stack

- Kotlin
- Android SDK (minimum SDK 26)
- Jetpack Compose and Material 3
- AndroidX Navigation Compose
- Room / SQLite
- Kotlin Coroutines and Flow / StateFlow
- KSP
- Gradle Kotlin DSL and Version Catalog

## Current functionality

- Dark user interface.
- Three main navigation destinations: Dashboard, My Car and Service.
- Local Room database with a `Car` entity.
- Display of multiple saved vehicles.
- Add-vehicle form with basic validation.
- Reactive vehicle list backed by Room `Flow` and a ViewModel.
- DAO methods prepared for vehicle update and logical/physical deletion; corresponding UI workflows are still in development.

## Planned functionality

- Complete vehicle CRUD, including edit and delete workflows.
- Service and repair history linked to a vehicle.
- Mileage history.
- Maintenance and document reminders.
- Expense tracking and statistics.
- Automated tests.
- REST API integration, subject to confirmation of course requirements.

## Project structure

```text
app/src/main/java/pl/merito/storchylo/autocare/
├── data/
│   ├── container/
│   ├── dao/
│   ├── database/
│   └── entity/
├── ui/
│   ├── components/
│   ├── navigation/
│   ├── screens/
│   ├── theme/
│   └── viewmodel/
└── MainActivity.kt
```

## Build and run

1. Install Android Studio and an Android SDK compatible with the project configuration.
2. Clone this repository.
3. Open the project root in Android Studio.
4. Allow Gradle to sync and download dependencies.
5. Run the `app` configuration on an Android emulator or a compatible device.

The project currently targets Android SDK 37 and supports Android 8.0 (API 26) and newer.

## Database

The app currently uses a local Room database named `autocare_database`. The implemented `cars` table stores vehicle details and timestamps, together with fields intended for soft deletion. The database schema will evolve as service history, mileage and reminder modules are added.

## Status and contribution

This repository contains an individual university coursework project under active development. Features and architecture may change as course requirements are clarified. The current implementation should be treated as an MVP foundation, not a finished production application.
