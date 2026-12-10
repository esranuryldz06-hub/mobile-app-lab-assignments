# Lab 2 — Task List Screen (Jetpack Compose)

A static Android UI screen built in Kotlin with **Jetpack Compose (Material 3)**, demonstrating modular `@Composable` architecture, layout primitives (`Column`, `Row`), `Modifier` chaining, and Android Studio `@Preview` annotations.

## Key Source Files

- [`app/src/main/java/com/example/tasklistscreen/TaskListScreen.kt`](./app/src/main/java/com/example/tasklistscreen/TaskListScreen.kt) — Contains the `Task` data model, all three required composable components (`TaskSummaryHeader`, `TaskItem`, `TaskListScreen`), and `@Preview` functions.
- [`app/src/main/java/com/example/tasklistscreen/MainActivity.kt`](./app/src/main/java/com/example/tasklistscreen/MainActivity.kt) — Entry `ComponentActivity` rendering `TaskListScreen` inside `TaskListScreenTheme`.
- [`app/src/main/java/com/example/tasklistscreen/ui/theme/Theme.kt`](./app/src/main/java/com/example/tasklistscreen/ui/theme/Theme.kt) — Material 3 light color scheme configuration.

## Composable Architecture

| Composable | Signature | Responsibility |
| --- | --- | --- |
| `TaskSummaryHeader` | `TaskSummaryHeader(title: String, remaining: Int, progress: Float)` | Renders the top summary card with category title (`"Today"`), remaining task count (`"2 tasks left"`), percentage readout, and a `LinearProgressIndicator`. |
| `TaskItem` | `TaskItem(title: String, dueDate: String, isCompleted: Boolean)` | Renders an individual task card containing a `Checkbox`, task `title`, and `dueDate`. Completed items show a checked box, muted colors, and `TextDecoration.LineThrough` on the title. |
| `TaskListScreen` | `TaskListScreen()` | Top-level scrollable screen combining `TaskSummaryHeader` at the top with a static list of `TaskItem` rows below. |

## Compose Concepts Demonstrated

- **Layouts (`Column` & `Row`):** `Column` arranges the summary header and task cards vertically; `Row` aligns the header text/percentage horizontally and aligns each `Checkbox` beside its task text column.
- **`Modifier` Ordering:** Uses chained modifiers (`fillMaxWidth()`, `padding(...)`, `height(...)`, `clip(...)`, `verticalScroll(...)`) where outer-to-inner order controls sizing, clipping, and spacing.
- **Static State Representation:** Per the assignment specification, the UI is static—tasks are held in an immutable `listOf(...)` and `Checkbox` uses `onCheckedChange = null`.
- **Android Studio Previews:** Includes `@Preview` functions for individual components (`TaskSummaryHeaderPreview`, `TaskItemPendingPreview`, `TaskItemCompletedPreview`) and the full screen (`TaskListScreenPreview`).

## How to Open & Build

1. Open `lab2-task-list-screen-compose` in **Android Studio**.
2. Open `TaskListScreen.kt` and click **Split** or **Design** in the top-right editor toolbar to inspect the rendered previews.
3. Or build the debug APK from the command line:

```bash
./gradlew assembleDebug
```

*(On Windows PowerShell, use `.\gradlew.bat assembleDebug`.)*
