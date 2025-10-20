# KMP GitHub PR Dashboard - Development Plan

This plan outlines the necessary steps to create a Kotlin Multiplatform (KMP) desktop application for managing your open GitHub Pull Requests.

---

## 1. Project Setup

- [x] **Set up IDE:** Install or update IntelliJ IDEA to the latest version.
- [x] **Install JDK:** Ensure a recent JDK (e.g., JDK 17) is installed and configured.
- [x] **Update Kotlin Plugin:** Verify the Kotlin plugin in IntelliJ IDEA is up-to-date.
- [x] **Create Project:** Generate a new KMP project using the Kotlin Multiplatform Wizard or the IntelliJ IDEA template, selecting the "Compose for Desktop" target.
- [x] **Review Project Structure:** Familiarize yourself with the `commonMain` and `desktopMain` source sets.

---

## 2. Architecture (MVVM)

- [ ] **Project Will Follow TDD** Write tests, execute them and see them fail, make the test pass.
- [X] **Define Models:** Create Kotlin `data class`es with `@Serializable` for `PullRequest` and `User` in `commonMain`.
- [ ] **Set up ViewModels:** Create a base ViewModel or individual ViewModels (e.g., `LoginViewModel`, `PrListViewModel`) in `commonMain`. Consider using a multiplatform ViewModel library for lifecycle management.
- [X] **Design Repositories:** Create a `GithubRepository` interface in `commonMain` and its implementation that will handle API calls, avoid using Impl suffix.
- [ ] **Structure UI:** Plan the Composable screens (`LoginScreen`, `DashboardScreen`) in `commonMain`.
- [ ] **Plan Platform-Specific Code:**
    - [ ] Define `expect` declarations in `commonMain` for token storage (`TokenStorage`) and opening URLs (`openUrlInBrowser`).
    - [ ] Create the `actual` implementations for these in `desktopMain`.

---

## 3. Feature Breakdown and Implementation

### GitHub Authentication
- [ ] **Choose Strategy:** Decide to use a GitHub Personal Access Token (PAT).
- [ ] **Implement Secure Storage:**
    - [ ] Create `expect class TokenStorage` in `commonMain`.
    - [ ] Implement `actual class TokenStorage` in `desktopMain` using `java.util.prefs.Preferences` to save and retrieve the token.
- [ ] **Build Login UI:** Create a `LoginScreen` Composable in `commonMain` with a `TextField` for the PAT and a "Login" button.
- [ ] **Implement Login Logic:** In the `LoginViewModel`, add a function to save the token using `TokenStorage` and navigate to the dashboard.

### Fetching and Displaying PRs
- [ ] **Configure Ktor:** Add Ktor dependencies and set up the `HttpClient` in `commonMain`.
- [ ] **Create GitHub API Service:** Implement a service class that makes authenticated calls to the GitHub API (`/user/pulls`) using Ktor.
- [ ] **Implement PR Fetching Logic:** In the `DashboardViewModel`, create a function to call the repository, fetch the PRs, and update the UI state.
- [ ] **Build PR List UI:**
    - [ ] Create a `DashboardScreen` Composable in `commonMain`.
    - [ ] Use a `LazyColumn` to display the list of PRs.
    - [ ] Design a Composable item (`PrListItem`) to display the title and repository of each PR.
    - [ ] Add a loading indicator (`CircularProgressIndicator`) that shows while PRs are being fetched.
    - [ ] Display an error message if the API call fails.

### Opening PRs in Browser
- [ ] **Implement Browser Interaction:**
    - [ ] Define `expect fun openUrlInBrowser(url: String)` in `commonMain`.
    - [ ] Implement `actual fun openUrlInBrowser` in `desktopMain` using `java.awt.Desktop`.
- [ ] **Add Click Handler:** Apply a `clickable` modifier to the `PrListItem` Composable to call `openUrlInBrowser` with the PR's URL.

### Logout
- [ ] **Add Logout Button:** Place a "Logout" button on the `DashboardScreen`.
- [ ] **Implement Logout Logic:**
    - [ ] Create a `logout()` function in the `DashboardViewModel`.
    - [ ] In this function, clear the PAT from `TokenStorage`.
    - [ ] Navigate the user back to the `LoginScreen`.

---

## 4. Dependencies (`build.gradle.kts`)

- [ ] **Add Ktor:**
    - [ ] `ktor-client-core`
    - [ ] `ktor-client-cio` (for desktop)
    - [ ] `ktor-client-content-negotiation`
    - [ ] `ktor-serialization-kotlinx-json`
- [ ] **Add Coroutines:** Ensure `kotlinx-coroutines-core` is included.
- [ ] **(Optional) Add Dependency Injection:**
    - [ ] Add Koin dependencies (`koin-core`).
- [ ] **(Optional) Add ViewModel Library:**
    - [ ] Add a multiplatform ViewModel library like `dev.icerock.moko:mvvm-compose`.
- [ ] **Verify Compose Dependencies:** Confirm that the standard Compose for Desktop libraries are correctly set up by the project template.

---
