# Basic example of MVVM with Repository

### How Dataflow works 

Here is the demonstration of how it works.

**View** → **ViewModel** → **Repository** → **Model** → **View** 

1. **View** calls a function on **ViewModel** (`increment()`).
2. **ViewModel** sets `isLoading = true` and launches a coroutine in `viewModelScope`.
3. **Repository** executes a `suspend` function (simulating a network call with `delay()`).
4. **ViewModel** receives the result, sets `isLoading = false`, and update `StateFlow`.
5. **View** recompose to hide the loading spinner and show the new count.