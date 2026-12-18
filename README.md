# Mobile Application Development — Lab Assignments

This repository contains completed Kotlin and Jetpack Compose lab assignments with inline code explanations, modular architecture, unit tests, and Android Studio previews.

## Repository Structure

| Lab | Project Directory | Topic | Technologies |
| --- | --- | --- | --- |
| **Lab 1** | [`lab1-digital-library-management/`](./lab1-digital-library-management) | Digital Library Management System | Kotlin OOP, `data class`, `MutableList`, Higher-Order Functions (`sortedByDescending`, `filter`, `removeAll`) |
| **Lab 2** | [`lab2-task-list-screen-compose/`](./lab2-task-list-screen-compose) | Static Task List Screen | Android, Jetpack Compose, Material 3 (`Column`, `Row`, `Card`, `Checkbox`, `LinearProgressIndicator`, `@Preview`) |
| **Lab 3** | [`lab3-task-list-screen-extension/`](./lab3-task-list-screen-extension) | Task List Screen Extension (Dynamic & Interactive) | Jetpack Compose State (`MutableState`, `rememberSaveable`, `toMutableStateList`), `LazyColumn`, `OutlinedTextField`, Custom Colors |
| **Lab 4** | [`lab4-task-details-navigation/`](./lab4-task-details-navigation) | Task Details & Screen Navigation | Jetpack Compose Navigation (`NavHost`, `rememberNavController`, route arguments), `TaskDetailsScreen`, Click-to-Details Flow |
| **Lab 5** | [`lab5-task-list-animations/`](./lab5-task-list-animations) | Task List & Details — Simple Animations | Jetpack Compose Animations (`Modifier.animateItem()`, `animateColorAsState`), Animated Filtering & Color Transitions |

## Quick Start

### Lab 1 — Digital Library Management System (Kotlin)
Run the main program or unit tests from `lab1-digital-library-management/`:

```bash
cd lab1-digital-library-management
./gradlew run
./gradlew test
```

*(On Windows PowerShell, use `.\gradlew.bat run` and `.\gradlew.bat test`.)*

### Lab 2 — Task List Screen (Jetpack Compose)
1. Open the [`lab2-task-list-screen-compose/`](./lab2-task-list-screen-compose) folder in **Android Studio**.
2. Sync Gradle and open `app/src/main/java/com/example/tasklistscreen/TaskListScreen.kt`.
3. Switch to **Split** or **Design** view to inspect the `@Preview` composables (`TaskListScreenPreview`, `TaskSummaryHeaderPreview`, `TaskItemPendingPreview`, `TaskItemCompletedPreview`), or run the app on an emulator/device.

To build the debug APK from the terminal:

```bash
cd lab2-task-list-screen-compose
./gradlew assembleDebug
```

### Lab 3 — Task List Screen Extension (Dynamic & Interactive)
1. Open [`lab3-task-list-screen-extension/`](./lab3-task-list-screen-extension) in **Android Studio**.
2. Sync Gradle and run the app on an emulator/device (or inspect `TaskListScreen.kt` previews) to test tapping any of the 20 task cards to toggle `isDone` and filtering tasks live via the search bar.

To run unit tests and build the debug APK from the terminal:

```bash
cd lab3-task-list-screen-extension
./gradlew testDebugUnitTest assembleDebug
```

### Lab 4 — Task Details & Screen Navigation
1. Open [`lab4-task-details-navigation/`](./lab4-task-details-navigation) in **Android Studio**.
2. Sync Gradle and run the app on an emulator/device (or inspect `TaskDetailsScreen.kt` and `TaskListScreen.kt` previews) to test tapping any task card to open its details screen and returning via the Back button.

To run unit tests and build the debug APK from the terminal:

```bash
cd lab4-task-details-navigation
./gradlew testDebugUnitTest assembleDebug
```

### Lab 5 — Task List & Details — Simple Animations
1. Open [`lab5-task-list-animations/`](./lab5-task-list-animations) in **Android Studio**.
2. Sync Gradle and run on an emulator/device to test `Modifier.animateItem()` filtering transitions in `LazyColumn`, `animateColorAsState()` card background transitions on checkbox toggle, and navigation to/from `TaskDetailsScreen`.

To run unit tests and build the debug APK from the terminal:

```bash
cd lab5-task-list-animations
./gradlew testDebugUnitTest assembleDebug
```

See each lab's dedicated `README.md` for full architectural details and explanations.
