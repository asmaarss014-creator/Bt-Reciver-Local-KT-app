# BluetoothNotify

Offline Bluetooth messaging app for Android.

## Features

- Username login
- Bluetooth messaging
- Chat UI
- Device selection
- Offline communication
- Lightweight app size
- No internet required

---

# Requirements

- Android Studio Hedgehog or newer
- JDK 17
- Android SDK 34
- Android phone with Bluetooth

---

# Create Project

## 1. Open Android Studio

Select:

```text
New Project
```

Choose:

```text
Empty Views Activity
```

---

# Project Settings

Use:

```text
Name: BluetoothNotify
Language: Kotlin
Minimum SDK: 26
```

Press:

```text
Finish
```

Wait for Gradle sync.

---

# Add Project Files

Replace generated files with your project code.

Important folders:

```text
app/src/main/java/com/example/bluetoothnotify/
```

and:

```text
app/src/main/res/
```

---

# Required Files

## Kotlin Files

```text
BluetoothService.kt
ChatActivity.kt
DeviceActivity.kt
Message.kt
MessageAdapter.kt
SelectedDevice.kt
UsernameActivity.kt
```

## Layout Files

```text
activity_chat.xml
activity_device.xml
activity_username.xml
item_message_friend.xml
item_message_me.xml
```

## Drawable Files

```text
bg_input.xml
bg_message_friend.xml
bg_message_me.xml
```

## Values Files

```text
colors.xml
themes.xml
```

---

# Build Gradle

Open:

```text
build.gradle.kts (Module : app)
```

Use Java 17:

```kotlin
sourceCompatibility = JavaVersion.VERSION_17
targetCompatibility = JavaVersion.VERSION_17
jvmTarget = "17"
```

---

# AndroidManifest

Make sure these permissions exist:

```xml
<uses-permission android:name="android.permission.BLUETOOTH"/>
<uses-permission android:name="android.permission.BLUETOOTH_ADMIN"/>
<uses-permission android:name="android.permission.BLUETOOTH_CONNECT"/>
<uses-permission android:name="android.permission.BLUETOOTH_SCAN"/>
```

---

# Run App

## Physical Device

### 1. Enable Developer Options

Go to:

```text
Settings
→ About Phone
→ Tap Build Number 7 times
```

---

### 2. Enable USB Debugging

Go:

```text
Settings
→ Developer Options
→ USB Debugging
```

Enable it.

---

### 3. Connect Phone

Use USB cable.

Allow:

```text
Allow USB Debugging
```

on phone.

---

### 4. Run App

In Android Studio:

```text
Run ▶
```

Select your device.

App installs automatically.

---

# Debug App

## View Logs

Open:

```text
Logcat
```

Filter:

```text
BluetoothNotify
```

Useful for:

- Bluetooth errors
- Crashes
- Connection problems
- XML issues

---

# Build APK

Go:

```text
Build
→ Build APK(s)
```

APK location:

```text
app/build/outputs/apk/debug/
```

---

# Install APK Manually

Copy APK to phone.

Open APK.

Press:

```text
Install
```

---

# GitHub Setup

## Create Repository

Go to GitHub.

Create new repository:

```text
BluetoothNotify
```

---

# Push Code

Open terminal inside project:

```bash
git init
git add .
git commit -m "Initial commit"
```

Connect repository:

```bash
git remote add origin https://github.com/YOUR_USERNAME/BluetoothNotify.git
```

Push:

```bash
git branch -M main
git push -u origin main
```

---

# Clone Project

```bash
git clone https://github.com/YOUR_USERNAME/BluetoothNotify.git
```

---

# Current Roadmap

## Phase 1

- Username system
- Chat UI
- Bluetooth communication

## Phase 2

- Notifications
- Background service
- Auto reconnect

## Phase 3

- SMS relay
- Notification listener
- Remote replies

## Phase 4

- Database
- Contacts
- Encryption
- File transfer

---

# Troubleshooting

## XML Parsing Error

Usually caused by:

- broken XML syntax
- missing closing tag
- wrong quotes
- text outside XML

---

## Java Error

Use:

```text
Gradle JDK = Embedded JDK 17
```

---

## Bluetooth Not Connecting

Check:

- Bluetooth enabled
- devices paired
- permissions allowed

---

# License
