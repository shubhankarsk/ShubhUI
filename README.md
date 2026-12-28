# iOS-Style Custom Launcher (Android)

A Kotlin + Jetpack Compose custom launcher designed for Android (such as the Samsung Galaxy S24 Plus) featuring:
- **Home Screen & Dock** with frosted glass styling and inward spring animations
- **Dynamic Island** component with idle, compact, and expanded states
- **Spotlight Search** pill to filter installed apps
- **Settings Screen** for customizing icon scale, blur, and Dynamic Island behavior
- **GitHub Actions Workflow** (`.github/workflows/build.yml`) to automatically build a downloadable APK

## How to Build the APK on GitHub
1. Create a new repository on GitHub.
2. Extract this zip file and upload all files/folders to the root of your repository (including the `.github` folder).
3. Go to the **Actions** tab in your GitHub repository.
4. Once the `Build Android APK` workflow finishes, download the **app-debug** artifact to get your installable `.apk`.
