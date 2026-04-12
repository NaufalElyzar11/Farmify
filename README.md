# 🌾 Farmify - Urban Farming Assistant

Welcome to **Farmify**, a modern and dynamic Android application built purely with **Jetpack Compose**. This project focuses on delivering a seamless and engaging **UI/UX experience** for urban farming enthusiasts!

> **Note:** This repository currently contains the **UI/UX implementation strictly**. There is no backend or database connected. All data is mock data for visualization purposes.

---

## ✨ Features Overview

The application features a fully designed and interactive user interface that covers various use cases for an agriculture/urban farming app:

- 🔒 **Login & Registration:** Clean, modern authentication screens with input validations and proper keyboard handling for a smooth user experience.
- 🏠 **Dashboard:** The central hub with quick access to all farming tools, including a beautiful staggered grid layout and an interactive side navigation drawer.
- 🌤️ **Weather Integration (UI):** A visually appealing weather card to keep users informed about the current climate conditions.
- 🌱 **Planting Guide:** A categorized and detailed encyclopedia to help users select and learn about different plants.
- 📏 **Space Calculator:** An interactive tool mock-up to help users plan their planting space efficiently.
- 🌺 **Mini Garden Visualization:** A visual space allowing users to imagine their setup before planting.
- 🤖 **AI Assistant:** A chat-like interface to simulate an AI helper answering farming-related inquiries.
- 🛒 **Marketplace:** A shop interface displaying agricultural products, seeds, and tools.
- 💬 **Forum:** A community space UI for users to share tips, ask questions, and engage with other farmers.

---

## 🎨 Tech Stack & UI Principles

- **Framework:** [Android Jetpack Compose](https://developer.android.com/jetpack/compose)
- **Language:** Kotlin (Version 11 Compatibility)
- **Architecture Idea:** MVVM-ready (currently utilizing state hoisting and UI-centric architecture)
- **Navigation:** Compose Navigation component for seamless transitions.
- **Design Language:** Material Design 3 (MD3) with custom modern tweaks featuring soft greens (`#388E3C`, `Color(0xFF8BC34A)`), whites, rounded corners (`24.dp`, `40.dp`), and sleek shadows.

---

## 🚀 Getting Started

Since this is purely a frontend Android application, running it is incredibly straightforward.

### Prerequisites

- **Android Studio:** Android Studio Hedgehog | 2023.1.1 or newer (or any version that fully supports Compose and AGP 8+).
- **Gradle:** Ensure Gradle sync is completed successfully upon opening the project.
- **SDK:** Minimum SDK is 26, Target SDK is 35.

### Steps to Run

1. Clone this repository to your local machine:
   ```bash
   git clone <repository_url>
   ```
2. Open **Android Studio** and select `Open an existing project`.
3. Navigate to the cloned folder and select it.
4. Let Gradle sync completely.
5. Select a device (Emulator or Physical Android Device) and click the **Run** button (▶️).
6. Explore the beautiful UI/UX!

---

## 🛠️ Recent Optimizations

- **Enhanced Input UX:** Upgraded all text fields (email, password) across the application to utilize specific `KeyboardOptions`. This triggers the correct system keyboard (e.g., '@' symbol for emails, obscured dots for passwords), greatly enhancing the form-filling experience.
- **Structural Padding:** Optimized grids and Spacers in the navigation and dashboard to prevent UI overlapping in distinct screen sizes.

---

## 📸 Screenshots

*(To be added... Feel free to take screenshots from your emulator and place them here!)*

---

Made with ❤️ by the Farmify Team.
