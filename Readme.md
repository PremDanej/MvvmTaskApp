# Android Jetpack Compose – MVVM Architecture Tutorial (Basic)

The goal is not just to make an application work. It's to understand:

1. What MVVM architecture is.
2. Why we use MVVM in Android development.
3. How Model, View, and ViewModel communicate.
4. How to manage UI state using `StateFlow`.
5. How to separate business logic from UI code.
6. How data flows through the application.

Let's build a simple Android application using **Kotlin + Jetpack Compose + MVVM Architecture** from
scratch.

We'll build a small **Task Manager application** where users can:

- Add a task.
- Display a list of tasks.
- Mark a task as completed.
- Delete a task.
  We'll initially store tasks in memory, so you can focus on understanding MVVM without database
  complexity.

### Understand MVVM architecture.

MVVM stands for:

- M – Model: Represents application data and data-related operations.
- V – View: Represents the UI (Jetpack Compose screens).
- VM – ViewModel: Handles UI-related business logic and exposes UI state.

![Architecture](assets/architecture.png)

### Understand complete workflow

This is the most important part of learning MVVM.

Let's understand what happens when you add a task.

![Workflow](assets/workflow.png)

### Workflow for other operations

| User action   | View             | ViewModel    | Repository   |
|---------------|------------------|--------------|--------------|
| Add Task      | addTask()        | addTask()    | addTask()    |
| Complete Task | toggleTask()     | toggleTask() | toggleTask() |
| Delete Task   | deleteTask()     | deleteTask() | deleteTask() |
| Display Task  | Observable state | Load tasks   | getTasks()   |

The key principle is:

`View → ViewModel → Repository → ViewModel → View`

The ViewModel controls the flow of data between the UI and the data layer.

