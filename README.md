# Temvora Android Template

A reusable Android application template that transforms existing websites into branded Android applications.

Built with **Kotlin** and **Jetpack Compose**, Temvora provides a customizable foundation for creating Android apps for different businesses without rebuilding the entire application for every project.

## Overview

Temvora Android Template is designed to simplify the process of turning an existing business website into a dedicated Android application.

Instead of manually customizing multiple parts of the project for every new business, the template provides centralized configuration for business information and application theming.

With just a few changes, developers can adapt the application to a new business, customize its visual identity, and use the same codebase for different projects.

## Key Features

- **Reusable Architecture:** Use the same Android project as the foundation for multiple business applications.
- **Centralized Business Configuration:** Manage business information from a single configuration file.
- **Customizable App Theme:** Adapt the application's visual appearance to match each website's branding.
- **Automatic UI Theming:** Apply theme changes consistently throughout the application.
- **Website Integration:** Use an existing website as the foundation of the Android app.
- **Faster Development:** Reduce repetitive configuration and customization work.
- **Extensible Foundation:** Customize and expand the template based on individual project requirements.

## Quick Customization Guide

One of the main advantages of Temvora is that business customization is centralized.

You mainly need to work with two locations:

### 1. Configure Business Information

Navigate to:

`app/src/main/java/com/tempelat/template/domain/model/BusinessInfo.kt`

Package:

```kotlin
com.tempelat.template.domain.model
```

Open the `BusinessInfo` file and enter your own business information.

This is where you can configure the business details used by the application.

Instead of searching through multiple files, you can manage the relevant business configuration from one place.

**Simply replace the existing values with your own business information.**

### 2. Customize the Application Theme

Navigate to the:

`ui.theme`

package.

This package contains the application's theme configuration.

You can customize the visual identity of the application to match your website, including:

- Primary colors
- Secondary colors
- Background colors
- Typography
- Text appearance
- Other theme-related styling

Once you update the theme configuration, the application automatically applies the new theme throughout the UI wherever those theme resources are used.

This makes it easy to create a visually consistent application that matches each business's website and brand identity.

## Getting Started

### Requirements

- Android Studio
- Android SDK
- A compatible JDK
- Basic knowledge of Kotlin and Android development

### Clone the Repository

```bash
git clone https://github.com/parsashahsavand/temvora-android-template.git
```

Navigate to the project directory:

```bash
cd temvora-android-template
```

### Open and Run

1. Open the project in Android Studio.
2. Allow Gradle to sync.
3. Configure the business information in `BusinessInfo.kt`.
4. Customize the application theme in `ui.theme`.
5. Build and run the application on an Android device or emulator.

## Project Structure

```text
temvora-android-template/
│
├── app/
│   └── src/
│       └── main/
│           └── java/
│               └── com/
│                   └── tempelat/
│                       └── template/
│                           ├── domain/
│                           │   └── model/
│                           │       └── BusinessInfo.kt
│                           │
│                           └── ui/
│                               └── theme/
│
├── gradle/
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
└── gradlew
```

*The structure above highlights the main customization locations.*

## Who Is This Template For?

Temvora Android Template is suitable for:

- Android developers building website-based applications.
- Developers working on multiple client projects.
- Freelancers and development teams looking for a reusable Android foundation.
- Businesses that want to extend their existing website into an Android application.

## Development Philosophy

The idea behind Temvora is simple:

**Configure once. Customize easily. Reuse efficiently.**

By separating business information and visual theming from the rest of the application, the template makes it easier to adapt the same foundation to different businesses while keeping customization organized and maintainable.

## About Temvora

Temvora focuses on making Android application development faster and more accessible by providing solutions built around existing websites.

This repository contains the reusable Android template developed as part of that workflow.

GitHub: https://github.com/parsashahsavand

## License

No license has currently been specified for this repository.

Unless a license is added, standard copyright restrictions apply.
