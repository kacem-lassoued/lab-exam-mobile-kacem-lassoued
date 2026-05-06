# ProjetMobileKacemLassoued

A modern Android quiz game developed in Kotlin using Jetpack Compose that challenges users to distinguish between Tunisian Roman monuments and international landmarks.

## 📱 Overview

**ProjetMobileKacemLassoued** is an educational mobile application designed to promote awareness of Tunisia's rich Roman archaeological heritage. The app presents users with image-based quiz questions, testing their knowledge of whether displayed monuments are located in Tunisia or elsewhere in the world.

### Key Features

- 🖼️ **Visual Quiz Format**: Image-based questions for engaging gameplay
- ⏱️ **Timed Questions**: Difficulty-dependent time limits (Easy: 20s, Medium: 15s, Hard: 10s)
- 🎯 **Scoring System**: Earn points based on difficulty level
  - Easy: 10 points
  - Medium: 20 points
  - Hard: 30 points
- 📚 **Educational Content**: Learn about Tunisian Roman monuments
- 🎨 **Modern UI**: Built with Material Design 3 and Jetpack Compose
- 🏗️ **Clean Architecture**: MVVM pattern with reactive state management

## 🛠️ Technologies Used

### Core Technologies
- **Kotlin** (v2.0.21) - Primary programming language
- **Android SDK** (API 24-36) - Target platform
- **Jetpack Compose** (2024.09.00) - UI framework
- **Navigation Compose** (2.8.5) - Screen navigation
- **Material Design 3** - UI components and design system
- **ViewModel & Flows** - State management and reactivity

### Build System
- **Gradle** with Kotlin DSL
- **Android Gradle Plugin** (v9.0.1)
- **Java Compatibility** - Version 11

### Testing
- **JUnit** - Unit testing
- **Espresso** - UI automation testing
- **Compose UI Testing Framework** - Compose-specific testing

## 📋 Prerequisites

- Android Studio (latest version)
- Java Development Kit (JDK) 11 or higher
- Android SDK with minimum API 24
- Gradle 8.0 or higher

## 🚀 Getting Started

### 1. Clone the Repository

```bash
git clone <repository-url>
cd ProjetMobileKacemLassoued
```

### 2. Open in Android Studio

1. Launch Android Studio
2. Select "Open an Existing Project"
3. Navigate to the project directory
4. Wait for Gradle sync to complete

### 3. Build and Run

#### Build the project:
```bash
./gradlew build
```

#### Run on Android Emulator or Device:
```bash
./gradlew installDebug
```

Or use Android Studio's "Run" button (Shift + F10).

### 4. Minimum Requirements

- **Minimum SDK**: API 24 (Android 7.0)
- **Target SDK**: API 36 (Android 16)
- **Phone RAM**: 2GB minimum (4GB recommended)
- **Screen Size**: 4.5 inches minimum

## 📁 Project Structure

```
ProjetMobileKacemLassoued/
│
├── app/                                          # Main application module
│   ├── src/
│   │   ├── main/
│   │   │   ├── AndroidManifest.xml             # App permissions and activities
│   │   │   ├── java/com/example/
│   │   │   │   └── projetmobilekacemlassoued/
│   │   │   │       ├── data/
│   │   │   │       │   └── Models.kt           # Data classes and quiz content
│   │   │   │       ├── navigation/
│   │   │   │       │   └── NavGraph.kt         # Navigation routes and logic
│   │   │   │       ├── ui/
│   │   │   │       │   ├── screens/            # Composable screens
│   │   │   │       │   │   ├── SplashScreen.kt
│   │   │   │       │   │   ├── MainMenuScreen.kt
│   │   │   │       │   │   ├── CategorySelectionScreen.kt
│   │   │   │       │   │   ├── DifficultyScreen.kt
│   │   │   │       │   │   ├── QuizScreen.kt
│   │   │   │       │   │   └── ResultsScreen.kt
│   │   │   │       │   └── theme/              # Theming and styling
│   │   │   │       ├── viewmodel/
│   │   │   │       │   └── QuizViewModel.kt    # State management
│   │   │   │       └── MainActivity.kt         # Entry point
│   │   │   ├── res/
│   │   │   │   ├── drawable/                  # Image assets (WebP format)
│   │   │   │   ├── values/                    # Colors, strings, themes
│   │   │   │   ├── mipmap-*/                  # App icons
│   │   │   │   └── xml/                       # System configurations
│   │   │   ├── androidTest/                   # Android instrumented tests
│   │   │   └── test/                          # Unit tests
│   │   └── build/                             # Build output (generated)
│   │
│   ├── build.gradle.kts                       # App-level build configuration
│   └── proguard-rules.pro                     # ProGuard/R8 rules
│
├── gradle/
│   └── libs.versions.toml                    # Centralized dependency management
│
├── build.gradle.kts                          # Project-level build configuration
├── settings.gradle.kts                       # Gradle settings
├── gradlew                                   # Gradle wrapper (Unix)
├── gradlew.bat                               # Gradle wrapper (Windows)
├── gradle.properties                         # Gradle properties
└── local.properties                          # Local SDK path (not committed)
```

## 🏗️ Architecture

### Design Pattern: MVVM (Model-View-ViewModel)

The application follows the MVVM architecture pattern for clean code separation and maintainability.

```
┌─────────────────────────────────────────┐
│            Compose Screens              │  ← View Layer
│  (SplashScreen, QuizScreen, etc.)       │
└────────────────┬────────────────────────┘
                 │
                 ↓
┌─────────────────────────────────────────┐
│        QuizViewModel & State             │  ← ViewModel Layer
│  (State Management, Business Logic)      │
└────────────────┬────────────────────────┘
                 │
                 ↓
┌─────────────────────────────────────────┐
│      Data Classes & QuizData             │  ← Model Layer
│  (Questions, Categories, Difficulty)    │
└─────────────────────────────────────────┘
```

### State Management

The app uses Kotlin Flows for reactive state management:

```kotlin
data class QuizUiState(
    val currentQuestions: List<Question> = emptyList(),
    val currentQuestionIndex: Int = 0,
    val score: Int = 0,
    val timeLeft: Int = 0,
    val difficulty: Difficulty = Difficulty.MEDIUM,
    val isGameOver: Boolean = false,
    val selectedCategory: Category? = null,
    val lastAnswerCorrect: Boolean? = null
)
```

## 🎮 Gameplay Flow

1. **Splash Screen** → Auto-advances to main menu
2. **Main Menu** → User selects "Start Quiz"
3. **Category Selection** → Choose quiz topic (currently Tunisian Monuments)
4. **Difficulty Selection** → Choose between Easy, Medium, Hard
5. **Quiz Gameplay** → Answer 10 image-based questions within time limits
6. **Results Screen** → View final score and option to restart

## 📊 Difficulty Settings

| Level | Time/Question | Points/Correct Answer |
|-------|---------------|-----------------------|
| Easy  | 20 seconds    | 10 points            |
| Medium| 15 seconds    | 20 points            |
| Hard  | 10 seconds    | 30 points            |

## 🖼️ Assets

### Image Resources

The app includes a curated collection of monument images in WebP format:

**Tunisian Monuments:**
- Amphitheatre of El Jem
- Dougga Theater
- Sbeitla Temple Complex
- Bulla Regia Villa
- Zaghouan Aqueducts
- Maktar Archaeological Site

**International Monuments:**
- Roman Colosseum (Italy)
- Pula Arena (Croatia)
- Leptis Magna (Libya)
- Various other landmarks

All images are optimized for mobile delivery using WebP compression.

## 🧪 Testing

### Run Unit Tests
```bash
./gradlew test
```

### Run UI Tests
```bash
./gradlew connectedAndroidTest
```

### Test Coverage

The project includes tests for:
- ViewModel state transitions
- Timer functionality
- Scoring algorithm
- Navigation flows
- UI interactions

## 🔧 Build Configuration

### Compile Specifications
- **Compile SDK**: 36
- **Min SDK**: 24
- **Target SDK**: 36
- **Source Compatibility**: Java 11
- **Target Compatibility**: Java 11

### Build Features
- **Jetpack Compose**: Enabled
- **Code Shrinking**: Disabled (for debug builds)

## 📱 Supported Devices

- **Android Versions**: 7.0 (API 24) - 16.0 (API 36)
- **Screen Sizes**: 4.5" - 6.7" (optimized for phones)
- **Orientations**: Portrait (primary), Landscape (adaptive)
- **Languages**: English, with internationalization support ready

## 🔒 Permissions

The app requests no dangerous permissions. It only requires standard app permissions defined in `AndroidManifest.xml`.

## 🚀 Performance Optimization

- **Image Format**: WebP for reduced file sizes
- **Lazy Composition**: Compose only renders visible UI
- **Coroutine-based Timer**: Efficient background timer
- **State Immutability**: Prevents unintended state mutations
- **Memory Management**: Proper coroutine cancellation

## 📈 Future Enhancements

### Planned Features
- [ ] Multi-language support (Arabic, French)
- [ ] Additional quiz categories
- [ ] Sound effects and animations
- [ ] Online leaderboards
- [ ] User accounts and progress tracking
- [ ] Offline mode with downloadable content
- [ ] Augmented Reality features
- [ ] Social media sharing

### Technical Improvements
- [ ] Database integration (Room)
- [ ] API integration (Retrofit)
- [ ] Dependency injection (Hilt)
- [ ] Firebase integration
- [ ] Performance monitoring

## 🐛 Known Issues

Currently, there are no known critical issues. Please report any bugs encountered.

## 🤝 Contributing

Contributions are welcome! To contribute:

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📝 Code Style

The project follows:
- Kotlin naming conventions
- Google's Android Kotlin Style Guide
- Material Design guidelines
- Clean Code principles

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 👤 Author

**Kacem Lassoued**
- Created: May 6, 2026
- Educational Project for Mobile Development Course

## 📞 Support and Contact

For questions or support:
- 📧 Email: kacem.lassoued@example.com
- 💬 GitHub Issues: Report bugs and request features

## 🙏 Acknowledgments

- Android development community
- Jetpack Compose team for excellent documentation
- Material Design team for design guidelines
- Tunisia's Ministry of Culture for historical data

## 📚 References and Resources

- [Android Developer Documentation](https://developer.android.com)
- [Jetpack Compose Documentation](https://developer.android.com/jetpack/compose)
- [Material Design 3](https://m3.material.io)
- [Kotlin Coroutines](https://kotlinlang.org/docs/coroutines-overview.html)
- [MVVM Architecture Pattern](https://en.wikipedia.org/wiki/Model%E2%80%93view%E2%80%93viewmodel)

---

**Last Updated**: May 6, 2026
**Version**: 1.0.0
**Status**: Active Development
