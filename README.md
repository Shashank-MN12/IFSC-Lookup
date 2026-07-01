# IFSC Lookup - Android Project

[![Android](https://img.shields.io/badge/Platform-Android-brightgreen.svg)](https://developer.android.com/)
[![Kotlin](https://img.shields.io/badge/Language-Kotlin-blue.svg)](https://kotlinlang.org/)
[![Compose](https://img.shields.io/badge/UI-Jetpack%20Compose-orange.svg)](https://developer.android.com/jetpack/compose)

A professional Android application designed to lookup bank details using IFSC codes. This project demonstrates modern Android development practices, including a clean architecture, reactive UI, and robust offline caching.

## 🚀 Overview

The application provides a seamless experience for users to find bank information (Branch, City, State, Address, etc.) by entering an IFSC code. It leverages a real-world REST API and implements an offline-first strategy to ensure data availability even without an internet connection.

## ✨ Key Features

- **Live API Integration**: Fetches real-time bank details from the [Razorpay IFSC API](https://ifsc.razorpay.com/).
- **Offline Cache**: Automatically saves successful lookups to a local Room database for instant retrieval later.
- **Recent History**: Quick access to previously searched IFSC codes.
- **Modern UI**: Built entirely with Jetpack Compose and Material 3 design principles.
- **Input Validation**: Ensures valid IFSC formats before making network requests.
- **Error Handling**: Gracefully handles network timeouts, invalid codes, and API errors.

## 🏗️ Architecture

The project follows the **MVVM (Model-View-ViewModel)** architectural pattern and incorporates principles of **Clean Architecture** to ensure maintainability and testability.

- **UI Layer (Compose)**: Uses state-hoisting and declarative UI to build a responsive interface.
- **ViewModel**: Manages UI state and communicates with the repository using Kotlin Coroutines.
- **Repository Layer**: Acts as a single source of truth, coordinating data between the Remote API and Local Database.
- **Data Layer**:
    - **Remote**: Retrofit service and Data Transfer Objects (DTOs).
    - **Local**: Room Database for persistent caching.
    - **Mappers**: Dedicated mapper functions to convert DTOs/Entities into UI-friendly Domain models.

## 🛠️ Tech Stack

- **Language**: [Kotlin](https://kotlinlang.org/)
- **UI Framework**: [Jetpack Compose](https://developer.android.com/jetpack/compose)
- **Dependency Injection**: Manual DI (Scalable for Hilt/Koin)
- **Networking**: [Retrofit 2](https://square.github.io/retrofit/) & [Gson](https://github.com/google/gson)
- **Database**: [Room Persistence Library](https://developer.android.com/training/data-storage/room)
- **Concurrency**: [Kotlin Coroutines](https://kotlinlang.org/docs/coroutines-overview.html)
- **Design**: [Material 3](https://m3.material.io/)

## 📂 Project Structure

```text
com.example.ifsclookup
├── data
│   ├── local      # Room Database, DAO, and Entities
│   ├── remote     # Retrofit Interface and DTOs
│   ├── repository # Repository implementation
│   └── mapper     # Data transformation logic
├── domain         # Domain/Business models
├── ui             # Compose Screens and ViewModels
│   └── theme      # Material 3 Theme configuration
└── MainActivity   # Entry point
```

## ⚙️ Getting Started

### Prerequisites
- Android Studio Ladybug (or newer)
- JDK 17
- Android Device/Emulator (API 26+)

### Installation
1. Clone the repository.
2. Open the project in Android Studio.
3. Allow Gradle to sync and download dependencies.
4. Run the `app` configuration.

## 📝 Future Improvements
- [ ] Implement Hilt for Dependency Injection.
- [ ] Add Unit and UI Tests (JUnit, Espresso/Compose Test).
- [ ] Support for Dark Mode.
- [ ] Share bank details via external apps.

---
