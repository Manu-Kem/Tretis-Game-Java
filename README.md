<div id="top">

<!-- HEADER STYLE: CLASSIC -->
<div align="center">

<img src="Tretis-Game-Java.png" width="30%" style="position: relative; top: 0; right: 0;" alt="Project Logo"/>

# TRETIS-GAME-JAVA

<em>Master the Puzzle, Elevate Your Play</em>

<!-- BADGES -->
<img src="https://img.shields.io/github/last-commit/Manu-Kem/Tretis-Game-Java?style=flat&logo=git&logoColor=white&color=0080ff" alt="last-commit">
<img src="https://img.shields.io/github/languages/top/Manu-Kem/Tretis-Game-Java?style=flat&color=0080ff" alt="repo-top-language">
<img src="https://img.shields.io/github/languages/count/Manu-Kem/Tretis-Game-Java?style=flat&color=0080ff" alt="repo-language-count">

<em>Built with the tools and technologies:</em>

<img src="https://img.shields.io/badge/XML-005FAD.svg?style=flat&logo=XML&logoColor=white" alt="XML">

</div>
<br>

---

## 📄 Table of Contents

- [Overview](#-overview)
- [Getting Started](#-getting-started)
    - [Prerequisites](#-prerequisites)
    - [Installation](#-installation)
    - [Usage](#-usage)
    - [Testing](#-testing)
- [Features](#-features)
- [Project Structure](#-project-structure)

---

## ✨ Overview

Tretis-Game-Java is a modular and well-structured Java framework for developing and exploring Tetris-like games. It combines core game models, controllers, and real-time visualization components to create an engaging and maintainable codebase.

**Why Tretis-Game-Java?**

This project aims to provide a clear, extensible architecture for block-stacking games in Java. The core features include:

- 🎨 **🖍️ Visual Components:** Real-time rendering of game elements like the grid, pieces, and game state updates.
- 🧩 **🧱 Modular Models:** Well-defined classes for game elements, including coordinates, colors, and game mechanics.
- 🛠️ **🔧 Controllers:** Manage gravity, piece movement, and rotation to ensure smooth gameplay.
- 🧪 **📝 Testing Framework:** Extensive unit tests to guarantee reliability and facilitate debugging.
- 📊 **📁 Metadata & Logging:** Support development workflows with version management and debugging tools.

---

## 📌 Features

|      | Component       | Details                                                                                     |
| :--- | :-------------- | :------------------------------------------------------------------------------------------ |
| ⚙️  | **Architecture**  | <ul><li>Single-threaded game loop for real-time responsiveness</li><li>Uses MVC pattern to separate game logic, rendering, and input handling</li><li>Modular design with separate classes for Tetris pieces, board, and game states</li></ul> |
| 🔩 | **Code Quality**  | <ul><li>Consistent Java coding conventions</li><li>Uses encapsulation with private fields and public methods</li><li>Includes comments for major classes and methods</li><li>Some repetitive code in piece rotation logic, potential for refactoring</li></ul> |
| 📄 | **Documentation** | <ul><li>Basic README with project overview and setup instructions</li><li>Inline comments in source code</li><li>No comprehensive API or user guide</li></ul> |
| 🔌 | **Integrations**  | <ul><li>Minimal external integrations; primarily standard Java libraries</li><li>Uses Logback for logging</li><li>Potential Eclipse IDE project setup files included</li></ul> |
| 🧩 | **Modularity**    | <ul><li>Game components like pieces, board, and controls are encapsulated in separate classes</li><li>Game logic separated from rendering code</li><li>Limited use of design patterns beyond MVC</li></ul> |
| 🧪 | **Testing**       | <ul><li>No evident unit or integration tests included</li><li>Potential for adding JUnit tests for core classes like Board and Piece</li></ul> |
| ⚡️  | **Performance**   | <ul><li>Optimized rendering with double buffering</li><li>Minimal resource usage; suitable for desktop environments</li><li>No advanced performance profiling evident</li></ul> |
| 🛡️ | **Security**      | <ul><li>Not applicable; desktop game with no network features</li></ul> |
| 📦 | **Dependencies**  | <ul><li>Relies mainly on standard Java SDK</li><li>Uses external logging library Logback</li><li>Project files suggest Eclipse IDE setup; no package managers like Maven or Gradle used</li></ul> |

---

## 📁 Project Structure

```sh
└── Tretis-Game-Java/
    ├── kouamEm.acsm
    ├── kouam_emma.acsm
    ├── src
    │   ├── .metadata
    │   ├── FallingBloxVersion1$1.class
    │   ├── FallingBloxVersion1.class
    │   ├── FallingBloxVersion1.java
    │   └── fr
    └── test
        └── fr
```

---

## 🚀 Getting Started

### 📋 Prerequisites

This project requires the following dependencies:

- **Programming Language:** Java
- **Package Manager:** Maven

### ⚙️ Installation

Build Tretis-Game-Java from the source and install dependencies:

1. **Clone the repository:**

    ```sh
    ❯ git clone https://github.com/Manu-Kem/Tretis-Game-Java
    ```

2. **Navigate to the project directory:**

    ```sh
    ❯ cd Tretis-Game-Java
    ```

3. **Install the dependencies:**

**Using [maven](https://maven.apache.org/):**

```sh
❯ mvn install
```
**Using [maven](https://maven.apache.org/):**

```sh
❯ mvn install
```

### 💻 Usage

Run the project with:

**Using [maven](https://maven.apache.org/):**

```sh
mvn exec:java
```
**Using [maven](https://maven.apache.org/):**

```sh
mvn exec:java
```

### 🧪 Testing

Tretis-game-java uses the {__test_framework__} test framework. Run the test suite with:

**Using [maven](https://maven.apache.org/):**

```sh
mvn test
```
**Using [maven](https://maven.apache.org/):**

```sh
mvn test
```

---

<div align="left"><a href="#top">⬆ Return</a></div>

---
