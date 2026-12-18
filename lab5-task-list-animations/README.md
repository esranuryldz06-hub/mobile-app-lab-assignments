# Lab 5 — Task List & Details — Adding Simple Animations (Jetpack Compose)

Extends the multi-screen Task List & Task Details application with **two state-driven Jetpack Compose animations** while keeping search filtering, checkbox toggling, and navigation fully intact.

## Key Source & Resource Files

- [`app/src/main/java/com/example/tasklistscreen/TaskListScreen.kt`](./app/src/main/java/com/example/tasklistscreen/TaskListScreen.kt) — Applies `Modifier.animateItem()` inside `LazyColumn` and `animateColorAsState()` inside `TaskItem`.
- [`app/src/main/java/com/example/tasklistscreen/ui/theme/Theme.kt`](./app/src/main/java/com/example/tasklistscreen/ui/theme/Theme.kt) — Defines distinct colors for incomplete (`TaskItemIncompleteColor`) and completed (`TaskItemCompletedColor`) card states.
- [`app/src/main/java/com/example/tasklistscreen/TaskDetailsScreen.kt`](./app/src/main/java/com/example/tasklistscreen/TaskDetailsScreen.kt) — Displays selected task details with a bottom `"Back"` button.
- [`app/src/main/java/com/example/tasklistscreen/Navigation.kt`](./app/src/main/java/com/example/tasklistscreen/Navigation.kt) — Manages navigation between `"task_list"` and `"task_details/{taskId}"`.
- [`app/src/main/java/com/example/tasklistscreen/Task.kt`](./app/src/main/java/com/example/tasklistscreen/Task.kt) — Holds `Task` state model, 20-task dataset, and `filterTasksByTitle()`.
- [`app/src/test/java/com/example/tasklistscreen/TaskAnimationsModelTest.kt`](./app/src/test/java/com/example/tasklistscreen/TaskAnimationsModelTest.kt) — Unit tests verifying distinct color states, unique `LazyColumn` keys, search filtering, and routes.

## Implemented Animations

### 1. List Filtering Transitions — `Modifier.animateItem()` (`TaskListScreen.kt`)
- Inside `LazyColumn`, `items(items = visibleTasks, key = { task -> task.id })` passes `modifier = Modifier.animateItem()` to each `TaskItem`.
- Typing in the search field smoothly fades out removed items, fades in matching items when cleared, and slides remaining items to their updated positions using stable `task.id` keys.

### 2. Completion Color Transition — `animateColorAsState()` (`TaskItem()`)
- Uses `animateColorAsState` with `tween(durationMillis = 350)` targeting:
  - `TaskItemIncompleteColor` (`#E3F2FD`) when `task.isDone.value` is `false`
  - `TaskItemCompletedColor` (`#E2E8F0`, softer muted shade) when `task.isDone.value` is `true`
- Toggling the task checkbox smoothly transitions the card's background color instead of snapping abruptly.

## How to Open, Test & Build

1. Open `lab5-task-list-animations` in **Android Studio**.
2. Run the app on an emulator or device to verify:
   - Smooth fade/slide animations in `LazyColumn` while typing/clearing search queries
   - Smooth card background color transition when toggling checkboxes
   - Navigating to `TaskDetailsScreen` on card click and returning with `Back`
3. Run unit tests and build the debug APK from the terminal:

```bash
./gradlew testDebugUnitTest assembleDebug
```

*(On Windows PowerShell, use `.\gradlew.bat testDebugUnitTest assembleDebug`.)*
