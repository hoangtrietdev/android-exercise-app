# GreetingApp Ecosystem 📱

A modern, modular Android application built with **Jetpack Compose** that features an iOS-style launcher hosting a suite of diverse mini-apps. This project demonstrates best practices in UI design, state management, and multi-activity architecture.

---

## 🌟 Key Features

The app acts as a central hub for the following features:

1.  **Greeting App**: A simple and clean entry point for personalized greetings.
2.  **Color App**: A dynamic UI experience that generates random vertical gradients and matching poetic atmosphere descriptions. Features a contrast-aware text system.
3.  **Todo Memo**: A persistent task manager. Tasks are saved to local internal storage as `tasks.json`. Features include adding, viewing, toggling completion, and deleting tasks.
4.  **Recipes App**: An image-rich culinary browser using **Coil** for asynchronous image loading. Includes detailed recipe views with ingredients and instructions.
5.  **My Quiz**: An interactive 10-question quiz on Object-Oriented Programming (OOP) with real-time scoring, progress tracking, and a final results screen.
6.  **BMI Calculator**: A health utility to calculate Body Mass Index with color-coded results and daily calorie intake suggestions based on fitness goals.

---

## 🛠 Tech Stack

-   **Language**: Kotlin
-   **UI Framework**: Jetpack Compose (Material 3)
-   **Architecture**: Multi-Activity with Shared Components & ViewModels
-   **Image Loading**: Coil
-   **State Management**: StateFlow & Compose State (`remember`, `mutableStateOf`)
-   **Data Persistence**: File Storage (JSON serialization)
-   **Navigation**: Native Android Intents

---

## 🏗 Project Structure

The project follows a modular structure for high reusability:

-   `MainActivity.kt`: The central iOS-style launcher.
-   `Activities/`: Dedicated activity files for each mini-app (e.g., `QuizActivity.kt`, `TodoActivity.kt`).
-   `Models.kt`: Centralized data classes used across the entire ecosystem.
-   `SharedComponents.kt`: Reusable UI elements like `ScreenWrapper` and `AppIcon`.
-   `TodoUtils.kt`: Isolated utility logic for file-based data persistence.

---

## 🚀 Getting Started

### Prerequisites

-   **Android Studio**: Ladybug (2024.2.1) or newer.
-   **JDK**: Version 11 or higher.
-   **Min SDK**: 24 (Android 7.0)

### Installation & Run

1.  **Clone the Repository**:
    ```bash
    git clone https://github.com/yourusername/GreetingApp.git
    ```

2.  **Open in Android Studio**:
    -   Launch Android Studio.
    -   Select `Open` and navigate to the cloned `GreetingApp` folder.
    -   Wait for Gradle to finish syncing.

3.  **Run the App**:
    -   Select a physical device or an emulator.
    -   Click the `Run` button (green play icon) or press `Shift + F10`.

---

## 📖 What You Can Learn From This Project

-   **iOS-Style Design in Compose**: How to build a grid-based launcher and mini-app transitions.
-   **Dynamic Theming**: Implementing contrast-aware text that changes color based on background luminance.
-   **Persistent Storage**: Saving and loading data using local JSON files without a full database.
-   **ViewModel Implementation**: Managing complex state (like a quiz) across orientation changes and UI updates.
-   **Clean Architecture**: Moving from a monolithic single-activity app to a modular, easy-to-maintain multi-activity structure.

---

## 🤝 Contributing

Feel free to fork this project and add your own mini-apps! 
1. Fork the Project
2. Create your Feature Branch (`git checkout -b feature/AmazingFeature`)
3. Commit your Changes (`git commit -m 'feat: Add some AmazingFeature'`)
4. Push to the Branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

---

## 📄 License

Distributed under the MIT License. See `LICENSE` for more information.
