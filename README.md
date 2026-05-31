
# AI Assistant Chat App 🤖

An Android AI Chat application built using Kotlin, Jetpack Compose, MVVM Architecture, Retrofit, and OpenRouter/Gemini API.

## Features

* AI-powered chat interface
* Modern Jetpack Compose UI
* MVVM Architecture
* Retrofit API integration
* Real-time messaging
* Material Design UI
* Splash Screen
* Clean and scalable code structure

## Tech Stack

* Kotlin
* Jetpack Compose
* MVVM
* Retrofit
* Coroutines
* Navigation Compose
* OpenRouter API

## Project Structure

com.yourpackage.app/
│
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/yourapp/
│   │   │   │   ├── ui/
│   │   │   │   │   ├── screens/
│   │   │   │   │   │   ├── home/
│   │   │   │   │   │   │   ├── HomeScreen.kt
│   │   │   │   │   │   │   ├── HomeViewModel.kt
│   │   │   │   │   │   │
│   │   │   │   │   │   ├── chat/
│   │   │   │   │   │   │   ├── ChatScreen.kt
│   │   │   │   │   │   │   ├── ChatViewModel.kt
│   │   │   │   │   │   │
│   │   │   │   │   │   └── settings/
│   │   │   │   │   │       ├── SettingsScreen.kt
│   │   │   │   │   │
│   │   │   │   │   ├── components/
│   │   │   │   │   │   ├── AppButton.kt
│   │   │   │   │   │   ├── MessageBubble.kt
│   │   │   │   │   │
│   │   │   │   │   └── theme/
│   │   │   │   │       ├── Color.kt
│   │   │   │   │       ├── Theme.kt
│   │   │   │   │       ├── Type.kt
│   │   │   │   │
│   │   │   │   ├── data/
│   │   │   │   │   ├── model/
│   │   │   │   │   │   ├── Message.kt
│   │   │   │   │   │
│   │   │   │   │   ├── repository/
│   │   │   │   │   │   ├── ChatRepository.kt
│   │   │   │   │   │
│   │   │   │   │   ├── remote/
│   │   │   │   │   │   ├── ApiService.kt
│   │   │   │   │   │   ├── GeminiClient.kt
│   │   │   │   │
│   │   │   │   ├── utils/
│   │   │   │   │   ├── Constants.kt
│   │   │   │   │   ├── Extensions.kt
│   │   │   │   │
│   │   │   │   ├── MainActivity.kt
│   │   │   │   └── MyApp.kt
│   │   │
│   │   ├── AndroidManifest.xml
│   │
│   ├── build.gradle
│
├── gradle/
├── build.gradle
├── settings.gradle
├── proguard-rules.pro
│
├── assets/
├── screenshots/
├── README.md
├── .gitignore


## Screenshots

### Splash Screen

<img width="600px" height="1200" alt="WhatsApp Image 2026-05-31 at 6 23 22 PM (1)" src="https://github.com/user-attachments/assets/a134a09d-e577-478f-8d94-fa4fdc48c6cd" />

### Chat Screen

<img width="600" height="1200" alt="WhatsApp Image 2026-05-31 at 6 23 22 PM (2)" src="https://github.com/user-attachments/assets/629ec807-d2b1-4bf3-9a92-31a6a8faa575" />
<img width="600" height="1200" alt="WhatsApp Image 2026-05-31 at 6 23 22 PM (3)" src="https://github.com/user-attachments/assets/694bdb0e-e5bf-46e3-8bdd-54ecb4a5316e" />

## Installation

### Clone Repository

```bash
git clone https://github.com/vishal1-k/AI-Assistant-Chat-.git
```

### Open Project

Open the project in Android Studio.



### Run App

Sync Gradle and run the application.

## Author

Vishal Kashyap

## License

This project is for learning and portfolio purposes.
