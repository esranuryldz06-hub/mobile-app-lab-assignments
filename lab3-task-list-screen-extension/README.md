# Lab 3 — Task List Screen Extension (Dynamic & Interactive Jetpack Compose)

An interactive extension of the Jetpack Compose Task List Screen introducing observable state (`MutableState<Boolean>`), tap-to-toggle task cards, live title search filtering (`OutlinedTextField`), performant scrolling (`LazyColumn`), a header icon (`tasklist.png`), and custom component background colors.

## Key Source & Resource Files

- [`app/src/main/java/com/example/tasklistscreen/Task.kt`](./app/src/main/java/com/example/tasklistscreen/Task.kt) — Defines `data class Task` (`id`, `title`, `dueDate`, `isDone: MutableState<Boolean> = mutableStateOf(false)`), the 20-item `createSampleTasks()` dataset, and `filterTasksByTitle()`.
- [`app/src/main/java/com/example/tasklistscreen/TaskListScreen.kt`](./app/src/main/java/com/example/tasklistscreen/TaskListScreen.kt) — Implements `TaskSummaryHeader`, interactive `TaskItem(task: Task)`, `TaskListScreen()`, and `@Preview` composables.
- [`app/src/main/java/com/example/tasklistscreen/ui/theme/Theme.kt`](./app/src/main/java/com/example/tasklistscreen/ui/theme/Theme.kt) — Defines the two custom colors (`TaskItemCardColor` and `TaskSummaryHeaderColor`) and Material 3 color scheme.
- [`app/src/main/java/com/example/tasklistscreen/MainActivity.kt`](./app/src/main/java/com/example/tasklistscreen/MainActivity.kt) — Entry `ComponentActivity` displaying `TaskListScreen`.
- [`app/src/main/res/drawable/tasklist.png`](./app/src/main/res/drawable/tasklist.png) — Header icon rendered beside `"My Tasks"`.
- [`app/src/test/java/com/example/tasklistscreen/TaskModelTest.kt`](./app/src/test/java/com/example/tasklistscreen/TaskModelTest.kt) — JUnit tests validating the 20-task dataset, `isDone` state toggles, and case-insensitive search filtering.

## Functional & Architecture Breakdown

### 1. Observable `Task` Data Model (`Task.kt`)
- Each `Task` stores `id: Int`, `title: String`, `dueDate: String`, and `isDone: MutableState<Boolean> = mutableStateOf(false)`.
- `createSampleTasks()` builds **20 `Task` objects** with unique IDs (`1..20`), distinct titles, and varied due dates.
- Because `isDone` is backed by Compose `MutableState`, mutating `task.isDone.value` triggers automatic recomposition in both `TaskItem` and `TaskSummaryHeader`.

### 2. Interactive `TaskItem(task: Task)`
- Accepts a single `task: Task` parameter and extracts `title`, `dueDate`, and `isDone.value`.
- Tapping anywhere on the card (via `Modifier.clickable`) or tapping the `Checkbox` toggles `task.isDone.value`.
- Completed items display a checked `Checkbox` and `TextDecoration.LineThrough` styling.

### 3. `TaskListScreen()` Header, Search & `LazyColumn`
- **Header Row:** Displays `tasklist.png` beside the `"My Tasks"` heading.
- **Summary Card:** `TaskSummaryHeader` updates remaining count and progress bar dynamically whenever tasks are toggled.
- **Live Search Input:** `OutlinedTextField` binds `query` using `rememberSaveable` + `by` delegate and filters tasks via `filterTasksByTitle(tasks, query)` on every keystroke.
- **LazyColumn:** Renders visible matching tasks with stable `key = { task -> task.id }` without nesting inside a `verticalScroll()` container.

### 4. Custom Color Theme
- **`TaskItemCardColor` (`#EEF6FA`):** Applied as the background of all `TaskItem` cards.
- **`TaskSummaryHeaderColor` (`#CDE9F6`):** Applied as the background of `TaskSummaryHeader`.

## How to Open, Test & Build

1. Open `lab3-task-list-screen-extension` in **Android Studio**.
2. Open `TaskListScreen.kt` in **Split** or **Design** view to inspect previews, or run the app on an emulator/device to test live search and card toggling.
3. Run unit tests and build the debug APK from the terminal:

```bash
./gradlew testDebugUnitTest assembleDebug
```

*(On Windows PowerShell, use `.\gradlew.bat testDebugUnitTest assembleDebug`.)*
