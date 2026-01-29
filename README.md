# 💬 Firebase Chat Application

A real-time Android chat application built with Kotlin and Firebase, featuring user authentication and instant messaging capabilities.

![Android](https://img.shields.io/badge/Platform-Android-green.svg)
![Kotlin](https://img.shields.io/badge/Language-Kotlin-blue.svg)
![Firebase](https://img.shields.io/badge/Backend-Firebase-orange.svg)
![License](https://img.shields.io/badge/License-MIT-yellow.svg)

## 📱 Screenshots

<p align="center">
  <img src="screenshots/login_screen.png" width="250" alt="Login Screen"/>
  <img src="screenshots/chat_screen.png" width="250" alt="Chat Screen"/>
</p>

## ✨ Features

- **🔐 User Authentication**
  - Email/Password registration and login
  - Anonymous login (guest mode)
  - Secure Firebase Authentication
  - Persistent login state

- **💬 Real-time Chat**
  - Instant message delivery
  - Live message updates
  - Message timestamps
  - Sender identification
  - Auto-scroll to latest messages

- **🎨 Modern UI**
  - Material Design components
  - Clean and intuitive interface
  - Responsive layouts
  - Dark theme support

## 🛠️ Tech Stack

- **Language**: Kotlin
- **Architecture**: MVVM pattern
- **Backend**: Firebase
  - Firebase Authentication
  - Cloud Firestore
- **UI**: Material Design Components
- **Build System**: Gradle (Kotlin DSL)
- **Min SDK**: 25 (Android 7.1)
- **Target SDK**: 36

## 📋 Prerequisites

Before you begin, ensure you have:

- Android Studio (latest version recommended)
- JDK 11 or higher
- An active Firebase account
- Android device or emulator (API 25+)

## 🚀 Getting Started

### 1. Clone the Repository

```bash
git clone https://github.com/yourusername/firebase-chat-application.git
cd firebase-chat-application
```

### 2. Firebase Setup

1. Go to [Firebase Console](https://console.firebase.google.com/)
2. Create a new project or select an existing one
3. Add an Android app with package name: `com.example.firebase_basedchatapplication`
4. Download the `google-services.json` file
5. Place it in the `app/` directory

### 3. Enable Firebase Services

**Authentication:**
- Navigate to Authentication → Sign-in method
- Enable Email/Password provider
- (Optional) Enable Anonymous provider

**Firestore Database:**
- Navigate to Firestore Database
- Create database in test mode
- Choose your preferred region

### 4. Configure Firestore Rules

For development, use these rules:

```javascript
rules_version = '2';
service cloud.firestore {
  match /databases/{database}/documents {
    match /messages/{messageId} {
      allow read: if request.auth != null;
      allow write: if request.auth != null;
    }
  }
}
```

⚠️ **Important**: Implement proper security rules before deploying to production!

### 5. Build and Run

1. Open the project in Android Studio
2. Sync Gradle files
3. Connect your device or start an emulator
4. Click Run ▶️

## 📂 Project Structure

```
app/src/main/java/com/example/firebase_basedchatapplication/
├── LoginActivity.kt      # User authentication screen
├── MainActivity.kt       # Main chat interface
├── Message.kt           # Message data model
└── MessageAdapter.kt    # RecyclerView adapter for messages
```

## 🔥 Firestore Data Structure

```
messages (collection)
└── {messageId} (document)
    ├── text: String
    ├── senderEmail: String
    ├── senderName: String
    └── timestamp: Long
```

## 🔒 Security Notes

- **Never commit `google-services.json`** to public repositories
- The file is already added to `.gitignore`
- Use environment-specific configurations for production
- Implement proper Firestore security rules
- Add rate limiting for message sending
- Validate all user inputs

## 🐛 Troubleshooting

| Issue | Solution |
|-------|----------|
| App crashes on startup | Ensure `google-services.json` is in `app/` directory |
| Authentication fails | Verify Email/Password is enabled in Firebase Console |
| Messages don't appear | Check Firestore security rules allow authenticated reads |
| Build errors | Sync Gradle files and clean/rebuild project |

## 📚 Documentation

For detailed setup instructions, see [FIREBASE_SETUP.md](FIREBASE_SETUP.md)

## 🤝 Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

1. Fork the project
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 👨‍💻 Author

Your Name - [@yourhandle](https://twitter.com/yourhandle)

## 🙏 Acknowledgments

- Firebase for backend infrastructure
- Material Design for UI components
- Android community for inspiration

## 📞 Support

If you have any questions or need help, please open an issue or contact [your.email@example.com](mailto:your.email@example.com)

---

⭐ Star this repo if you find it helpful!
