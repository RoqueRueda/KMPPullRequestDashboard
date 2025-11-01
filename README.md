# KMP GitHub PR Dashboard

This is a Kotlin Multiplatform project for a desktop application that helps you manage your open GitHub Pull Requests.

<img width="1512" height="510" alt="Captura de pantalla 2025-11-01 a la(s) 2 53 19 p m" src="https://github.com/user-attachments/assets/12a4f51b-f88b-441a-ab3f-ce0c34f98a93" />

## Features

*   Fetches and displays a list of your open Pull Requests from GitHub.
*   Allows opening any Pull Request in your default web browser.
*   Securely stores your GitHub Personal Access Token (PAT) locally.
*   Built with Jetpack Compose for a modern, declarative UI.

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

## Build and Run

### Running the application

To build and run the development version of the desktop app, use the run configuration from the run widget in your IDE’s toolbar or run it directly from the terminal:

*   on macOS/Linux
    ```shell
    ./gradlew :composeApp:run
    ```
*   on Windows
    ```shell
    .\gradlew.bat :composeApp:run
    ```

### Running Tests

To run the unit tests continuously on the JVM target:

```shell
./gradlew jvmTest --continuous
```

## Libraries Used

*   [Jetpack Compose](https://www.jetbrains.com/lp/compose-multiplatform/) for the user interface.
*   [Ktor](https://ktor.io/) for making HTTP requests to the GitHub API.
*   [Kotlinx Coroutines](https://kotlinlang.org/docs/coroutines-overview.html) for managing background threads.
*   [Kotlinx Serialization](https://kotlinlang.org/docs/serialization.html) for parsing JSON.
