# EatOO – Smart Food Price Comparator

A Kotlin + Jetpack Compose Android app that compares food prices across Zomato, Swiggy, and Zepto.

## 🚀 Setup Instructions

### Prerequisites
- Android Studio Hedgehog (2023.1.1) or newer
- JDK 11 or higher
- Android SDK with API 24+ installed
- Internet connection (for Gradle sync and API calls)

### Steps to Open and Run

1. **Unzip** the project to a folder of your choice.

2. **Open Android Studio** → `File` → `Open` → select the `EatOO` folder.

3. **Gradle Sync**: Android Studio will automatically detect the project and start Gradle sync.
   - If prompted about the Gradle wrapper, click **"OK"** or **"Use Gradle Wrapper"**.
   - If the `gradle-wrapper.jar` is missing or corrupt, run:
     ```
     gradle wrapper --gradle-version 8.7
     ```
     inside the project root, OR go to `File → Project Structure → Project` and set Gradle version to `8.7`.

4. **Wait** for indexing and sync to complete (2–5 minutes on first run).

5. **Run**: Click the ▶️ Run button or press `Shift+F10`.
   - Select an emulator (API 24+) or a connected physical device.

### If Gradle Wrapper JAR Is Missing
Android Studio will prompt you to re-download it. Click **"OK"** to let it regenerate.
Alternatively, from the terminal inside the project root:
```bash
gradle wrapper
```

## 📱 App Features

| Screen | Description |
|--------|-------------|
| **Home** | Search bar, category filter, "Compare Prices" button |
| **Results** | LazyColumn of food cards with 3-platform price comparison |
| **Detail** | Full details, price bars, "Order Now" button (simulated) |
| **AI Dashboard** | Analytics placeholder with simulated charts |

## 🏗️ Architecture

```
com.eato.foodcomparator/
├── data/
│   ├── api/          # Retrofit + MealDB API service
│   ├── model/        # Data classes + price simulation
│   └── repository/   # FoodRepository (MVVM)
├── navigation/       # NavHost + Routes
├── ui/
│   ├── components/   # Shared composables
│   ├── screens/      # Home, Results, Detail, Placeholder
│   └── theme/        # Material3 colors & theme
├── viewmodel/        # FoodViewModel + UiState
└── MainActivity.kt
```

## 🔌 APIs Used
- **TheMealDB** (free, no key required): `https://www.themealdb.com/api/json/v1/1/`
- Prices for Zomato, Swiggy, and Zepto are **simulated** deterministically from the food name and random factors.

## 📦 Dependencies
- Jetpack Compose + Material3
- Retrofit2 + OkHttp3
- Coil (image loading)
- Navigation Compose
- ViewModel + Coroutines
