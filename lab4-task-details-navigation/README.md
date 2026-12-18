# Lab 4 — Task Details & Screen Navigation (Jetpack Compose)

Extends the Task List Screen application with multi-screen navigation using **Jetpack Compose Navigation (`navigation-compose`)**, adding a dedicated **Task Details Screen** and click-to-open navigation from each task card.

## Key Source & Resource Files

- [`app/src/main/java/com/example/tasklistscreen/TaskDetailsScreen.kt`](./app/src/main/java/com/example/tasklistscreen/TaskDetailsScreen.kt) — Implements `TaskDetailsScreen(task: Task, onBack: () -> Unit)` and `TaskDetailsScreenPreview()`.
- [`app/src/main/java/com/example/tasklistscreen/Navigation.kt`](./app/src/main/java/com/example/tasklistscreen/Navigation.kt) — Defines `Routes` and `AppNavigation()` with `rememberNavController()` and `NavHost`.
- [`app/src/main/java/com/example/tasklistscreen/TaskListScreen.kt`](./app/src/main/java/com/example/tasklistscreen/TaskListScreen.kt) — Updates `TaskItem(task, onClick)` so tapping a task card navigates to that task's details screen, while the `Checkbox` toggles `isDone`.
- [`app/src/main/java/com/example/tasklistscreen/Task.kt`](./app/src/main/java/com/example/tasklistscreen/Task.kt) — Holds `Task` state model, 20-task dataset (`createSampleTasks()`), and `filterTasksByTitle()`.
- [`app/src/main/java/com/example/tasklistscreen/MainActivity.kt`](./app/src/main/java/com/example/tasklistscreen/MainActivity.kt) — Hosts `AppNavigation()` inside `TaskListScreenTheme`.
- [`app/src/test/java/com/example/tasklistscreen/NavigationAndTaskTest.kt`](./app/src/test/java/com/example/tasklistscreen/NavigationAndTaskTest.kt) — Unit tests verifying route formatting, dataset integrity, and live search/status sync.

## Architecture & Navigation Flow

### 1. `TaskDetailsScreen(task: Task, onBack: () -> Unit)`
- Displays `"Task Details"` heading, `task.title`, `task.dueDate`, completion status (`"Status: Done"` / `"Status: Not done"`), and `"Task ID: ${task.id}"`.
- Anchors a full-width `"Back"` button at the bottom of the screen using `Spacer(Modifier.weight(1f))`.

### 2. `AppNavigation()` (`Navigation.kt`)
- Instantiates `navController = rememberNavController()` inside `AppNavigation()`.
- Keeps `NavController` out of screen composables by passing `onTaskClick` and `onBack` lambdas for clean separation of concerns.
- Defines two destinations inside `NavHost`:
  - `"task_list"` (`startDestination`) -> renders `TaskListScreen`, navigating to `"task_details/${selectedTask.id}"` with `launchSingleTop = true`.
  - `"task_details/{taskId}"` -> extracts `taskId` (`NavType.IntType`), resolves the matching `Task`, and renders `TaskDetailsScreen` with `popBackStack()` guarded by `previousBackStackEntry != null`.

### 3. Updated `TaskItem(task: Task, onClick: () -> Unit)`
- Clicking anywhere on the `Card` invokes `onClick()`, opening the details screen for that specific task.
- Tapping the `Checkbox` updates `task.isDone.value`, immediately syncing both `TaskSummaryHeader` and the status shown on `TaskDetailsScreen`.

## How to Open, Test & Build

1. Open `lab4-task-details-navigation` in **Android Studio**.
2. Inspect `TaskDetailsScreen.kt` or `TaskListScreen.kt` in **Split / Design** view, or run on an emulator/device to test clicking any task card and navigating back.
3. Run unit tests and build the debug APK from the terminal:

```bash
./gradlew testDebugUnitTest assembleDebug
```

*(On Windows PowerShell, use `.\gradlew.bat testDebugUnitTest assembleDebug`.)*
