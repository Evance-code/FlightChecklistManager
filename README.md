# Overview

As a software engineer, I want to build useful apps for the devices people carry every day, and Android is one of the most common platforms. This repository holds two versions of a flight checklist tool, written in Kotlin. The first is a console program, and the second is an Android app that grew out of it.

**FlightChecklistApp (Android app, in the `android-app` folder)** lets a user keep several flight checklists, such as pre-departure or turnaround. On the home screen, the user types a name and taps Add to create a checklist, and each checklist shows how many tasks it has and the percentage done. Tapping a checklist opens a second screen, where the user adds tasks with a priority (normal, high, or low), ticks tasks as done, deletes tasks, and sees the progress update right away. A Back button returns to the home screen. Checklists and tasks are saved on the phone, so they are still there when the app is closed and opened again.

**FlightChecklistManager (console program, in the `src` folder)** is the first version, which I wrote in Kotlin to learn the language. It uses the same ideas (a Task data class and a Checklist class) in a text menu.

My purpose in creating the Android app was to learn how a mobile app is built: screens, user input, moving between screens, and saving data on the device. I reused my Kotlin code from the console version, which shows how code can grow into a bigger project.

[Software Demo Video (Android app)](http://youtube.link.goes.here)

[Software Demo Video (console program)](https://youtu.be/3yYBdPBvpHY)

# Development Environment

I used Android Studio to write the app and run it on the Android emulator (a Pixel 4a with Android 14). I used IntelliJ IDEA for the console version, Git to track the code, and GitHub to publish it.

The app is written in Kotlin. The screens are built with Jetpack Compose and Material 3. Data is saved with Android's SharedPreferences, and the checklists are stored as JSON text using the built-in org.json library.

# Useful Websites

* [Android Developers: Build your first app](https://developer.android.com/training/basics/firstapp)
* [Android Basics with Compose](https://developer.android.com/courses/android-basics-compose/course)
* [Kotlin Documentation](https://kotlinlang.org/docs/home.html)
* [Jetpack Compose Documentation](https://developer.android.com/compose)
* [Save key-value data with SharedPreferences](https://developer.android.com/training/data-storage/shared-preferences)

# Future Work

* Allow editing the name of a checklist or task, and deleting a whole checklist.
* Keep the open checklist when the phone is turned sideways.
* Store tasks in a Room database instead of SharedPreferences.
* Add reminders and a "reset all tasks" button to reuse a checklist for the next flight.
