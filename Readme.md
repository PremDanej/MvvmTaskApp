# Android Jetpack Compose – MVVM Architecture Tutorial (ROOM)

Previously, Build Task Manager application and used an in-memory MutableList to store tasks. The problem was that all tasks disappeared when the application process was killed.

This time, I integrated Room Database so tasks remain saved even after closing and reopening the application.

### What's new?

1. Room Database.
2. Entity.
3. DAO (Data Access Object).
4. Database class.
5. Repository integration.
6. Kotlin Flow.
7. Coroutines and viewModelScope.
8. Reactive UI updates.

### Old architecture.

Previous:

![Architecture](assets/architecture.png)

Now:

![UpdatedArchitecture](assets/updated_architecture.png)


### Adding External Dependencies

In version catalog libs

```toml
ksp = { id = "com.google.devtools.ksp", version = "2.3.12" }
```

In app-level `build.gradle.kts.`

``` kotlin
plugin {
    alias(libs.plugins.ksp)
}
```

```kotlin
dependencies {

    val roomVersion = "2.8.5"

    // Room
    implementation("androidx.room:room-runtime:$roomVersion")

    // Room compiler
    ksp("androidx.room:room-compiler:$roomVersion")

    // ViewModel and lifecycle
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.9.4")
    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.9.4")

    // Coroutines
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.10.2")
}
```

### Previous architecture

`View → ViewModel → Repository → In memory List`

### New architecture

`View → ViewModel → Repository → DAO → Room Database`

### Changed from previous application (Basic-mvvm)

| Basic Privious MVVM              | MVVM With ROOM                  |
|----------------------------------|---------------------------------|
| Mutable List                     | Room Database                   |
| Synchronous repo                 | Suspend repo operations         |
| List                             | Flow                            |
| Manual state refresh             | Automatic database obseravation |
| In-memory storage                | Persistent storage              |
| Data disappears after app killed | Data remains saved              |


