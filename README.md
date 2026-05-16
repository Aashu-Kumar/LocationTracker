# Location Tracker Android App

A modern Android application built using Kotlin that tracks live user location, stores tracking sessions locally, and displays travelled paths on Google Maps.

---

## Features

- Start live location tracking
- Stop tracking
- Runtime location permissions
- Save tracking history locally
- View previous tracking sessions
- Draw travelled path on Google Maps
- Distance calculation
- Duration tracking
- Modern Material UI

---

## Tech Stack

- Kotlin
- MVVM Architecture
- Repository Pattern
- Room Database
- Coroutines
- Flow
- Google Maps SDK
- Fused Location Provider API
- RecyclerView

---

## Screenshots

### Home Screen

![Home Screen](screenshots/home1.jpg)
![Home Screen](screenshots/home2.jpg)

### Tracking History

![History Screen](screenshots/history.jpg)

### Map Screen

![Map Screen](screenshots/map.jpg)

### Working Proof

![Working Proof](screenshots/video.mp4)

---

## Setup Instructions

### 1. Clone Repository

```bash
git clone YOUR_GITHUB_REPOSITORY_LINK
```

### 2. Open Project

Open the project in Android Studio.

### 3. Add Google Maps API Key

Inside:

```kotlin
app/build.gradle.kts
```

Replace:

```kotlin
manifestPlaceholders["MAPS_API_KEY"] = "YOUR_GOOGLE_MAPS_API_KEY"
```

with your own API key.

### 4. Sync Gradle

### 5. Run App

Run the application on emulator or physical Android device.

---

## Permissions Used

- ACCESS_FINE_LOCATION
- ACCESS_COARSE_LOCATION
- INTERNET

---

## Architecture

The app follows:

- MVVM Architecture
- Repository Pattern
- Room Database Layer
- ViewModel + Flow

---

## Author

Aashu Kumar