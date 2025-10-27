# KMP GitHub PR Dashboard

This is a Kotlin Multiplatform project for a desktop application that helps you manage your open GitHub Pull Requests.

## Setup

Before running the application, you need to provide a GitHub Personal Access Token (PAT).

1.  Create a `local.properties` file in the root of the project.
2.  Add your GitHub PAT to the `local.properties` file like this:

    ```properties
    github.token=YOUR_GITHUB_TOKEN
    ```

## Architecture

This project follows the **Model-View-ViewModel (MVVM)** architecture.

*   **Model:** Represents the data and business logic. In this project, the models are Kotlin `data class`es like `PullRequest` and `User`.
*   **View:** The UI of the application, built with Jetpack Compose. The views observe the ViewModel for data changes and forward user interactions to it.
*   **ViewModel:** Acts as a bridge between the Model and the View. It's responsible for fetching and preparing data for the UI and handling user input.

## Development Workflow

The project follows a **double-loop Test-Driven Development (TDD)** approach.

1.  **Outer Loop (UI Test):**
    *   Start by writing a high-level UI test that describes a new feature or user interaction.
    *   Run this test and watch it fail. This failing test defines the goal.

2.  **Inner Loop (Unit Tests):**
    *   To make the UI test pass, break down the problem and write unit tests for the underlying components (e.g., ViewModels, Repositories).
    *   Run the unit tests and see them fail.
    *   Write the necessary business logic and implementation code to make the unit tests pass.
    *   Refactor the implementation code as needed while keeping the unit tests green.

3.  **Closing the Loop:**
    *   Once the inner loop is complete (all unit tests pass), run the initial UI test again. It should now pass.
    *   Refactor the UI and related code if necessary.

## Build and Run Desktop (JVM) Application

To build and run the development version of the desktop app, use the run configuration from the run widget in your IDE’s toolbar or run it directly from the terminal:

To run tests in a continuos way

``` shell
    ./gradlew jvmTest --continuous
```

*   on macOS/Linux
    ```shell
    ./gradlew :composeApp:run
    ```
*   on Windows
    ```shell
    .\gradlew.bat :composeApp:run
    ```
