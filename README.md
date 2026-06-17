# 🎮 Numystery

A console-based Java application designed with clean architecture and Object-Oriented Programming principles. Players attempt to guess a randomly generated number within a limited number of attempts while earning points based on difficulty level and performance.

---

## 🚀 Features

- Multiple Difficulty Levels (Easy, Medium, Hard)
- Dynamic Score Calculation
- Limited Guess Attempts
- Persistent Leaderboard
- Gameplay Statistics Tracking
- Menu-Driven Navigation
- File-Based Data Persistence
- Modular and Maintainable Architecture
- Maven-Based Project Management

---

## ⚙️ Core Functionality

### 🎯 Start Game
Players enter their name and choose a difficulty level.

### 🎲 Random Number Generation
A random number is generated based on the selected difficulty.

### 🔍 Guess Evaluation
The application provides real-time feedback:

- Too High
- Too Low
- Correct Guess

### 🏆 Score Management
Scores are calculated based on:

- Selected Difficulty
- Remaining Attempts

### 📊 Statistics Tracking
Tracks gameplay metrics such as:

- Games Played
- Session Activity

### 📁 Leaderboard Management
Stores player scores in a persistent leaderboard file for future reference.

---

## 🏗️ Application Workflow

```text
Main
 │
 ▼
GameController
 │
 ├── Start Game
 │      │
 │      ▼
 │    Game
 │      │
 │      ▼
 │    Round
 │      │
 │      ├── NumberGenerator
 │      ├── GuessEvaluator
 │      └── ScoreManager
 │
 ├── View Leaderboard
 │      │
 │      ▼
 │   LeaderboardService
 │
 ├── View Statistics
 │      │
 │      ▼
 │   StatisticsService
 │
 └── Exit Application
```

---

## 📂 Project Structure

```text
number-guessing-game
│
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com.game
│   │   │
│   │   │   ├── Main.java
│   │   │
│   │   │   ├── controller
│   │   │   │   └── GameController.java
│   │   │
│   │   │   ├── game
│   │   │   │   ├── Game.java
│   │   │   │   ├── Round.java
│   │   │   │   └── ScoreManager.java
│   │   │
│   │   │   ├── model
│   │   │   │   ├── Player.java
│   │   │   │   └── Difficulty.java
│   │   │
│   │   │   ├── service
│   │   │   │   ├── NumberGenerator.java
│   │   │   │   ├── GuessEvaluator.java
│   │   │   │   ├── LeaderboardService.java
│   │   │   │   └── StatisticsService.java
│   │   │
│   │   │   ├── ui
│   │   │   │   ├── Menu.java
│   │   │   │   └── ConsoleFormatter.java
│   │   │
│   │   │   └── util
│   │   │
│   │   └── resources
│   │       └── application.properties
│
├── leaderboard.txt
├── statistics.txt
├── pom.xml
└── README.md
```

---

## 🛠️ Tech Stack

| Technology | Purpose |
|------------|----------|
| Java | Core Application Development |
| Maven | Build & Dependency Management |
| OOP | Application Design |
| File Handling | Data Persistence |
| Collections Framework | Data Processing |
| VS Code | Development Environment |

---

## 🧩 Design Principles

- Separation of Concerns
- Modular Architecture
- Reusable Components
- Clean Code Practices
- Layered Application Design

---

## ▶️ How to Run

### Clone Repository

```bash
git clone <repository-url>
```

### Navigate to Project

```bash
cd number-guessing-game
```

### Compile Project

```bash
mvn clean compile
```

### Run Application

```bash
mvn exec:java "-Dexec.mainClass=com.game.Main"
```

---

## 📸 Sample Execution

```text
================================
NUMBER GUESSING GAME PRO
================================

1. Start Game
2. View Leaderboard
3. View Statistics
4. Exit

Select Option: 1

Enter Player Name: John

================================
SELECT DIFFICULTY
================================

1. Easy
2. Medium
3. Hard

Choice: 2

Enter Guess: 50
Too High

Enter Guess: 25
Too Low

Enter Guess: 33
Correct!

================================
GAME RESULT
================================

Player : John
Score  : 280
```

---

## 🎯 Future Enhancements

- JUnit Test Coverage
- Logging Framework Integration
- MySQL Database Integration
- Leaderboard Ranking System
- Multi-Round Gameplay
- REST API Version
- Spring Boot Migration

---

### Developed with Java ☕ and a passion for clean, scalable software design.
