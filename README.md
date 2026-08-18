# Native Files Shortcut (Saf Dosyalar)

![Android](https://img.shields.io/badge/Platform-Android-brightgreen.svg)
![License](https://img.shields.io/badge/License-MIT-blue.svg)
![APK Size](https://img.shields.io/badge/APK%20Size-<1%20MB-orange.svg)
[![Download APK](https://img.shields.io/badge/Download-APK-blueviolet.svg)](https://drive.google.com/file/d/17uaSR1toR96khif8P6Xhd1A8R4Gx_Fgj)

An ultra-lightweight Android utility tool to access the hidden stock system file manager (DocumentsUI). Specifically designed for devices where the native files icon is hidden by custom manufacturer skins (like Lenovo ZUI).

## 📥 Download

You can download the latest APK and try it on your device:
👉 [**Download Native Files Shortcut APK**](https://drive.google.com/file/d/17uaSR1toR96khif8P6Xhd1A8R4Gx_Fgj)

## 🚀 Key Features

*   **Smart Bridge:** Instant access to the stock, ad-free system files interface.
*   **System File Picker:** Acts as a `GET_CONTENT` provider for other apps.
*   **Quick Settings Tile:** Access your files directly from the notification panel.
*   **Storage Status Shortcut:** Quick deep-link to system storage analysis via long-press.
*   **Ultra-Small & Fast:** Optimized Java implementation with zero external dependencies (< 1MB APK).
*   **Privacy First:** No data collection, no internet permission required.

## 📱 Compatibility

*   **Minimum Android Version:** Android 7.0 (API 24) or higher.
*   **Optimized for:** Android 15 (API 37).
*   **Supported Devices:** Works on all Android smartphones and tablets. Especially useful for Lenovo (ZUI), Xiaomi (MIUI/HyperOS), etc.

## 🛠 Technical Details

*   **Language:** Pure Java (Optimized for minimal footprint).
*   **Minimum SDK:** API 24.
*   **Target SDK:** API 37.
*   **Localization:** Fully supports English and Turkish.

## 💡 Why This App? (Philosophy)

Why use 3rd party file managers (X-plore, FileManager, etc.) that might compromise your data security with ads or potential backdoors? 

Android provides a perfectly simple, secure, and ad-free "Files" application (DocumentsUI) built directly into the OS. Many manufacturers hide this app to promote their own versions or Google's "Files by Google" which requires more data permissions. This project is a practical and secure bridge to use what Android already offers, without needing an Activity Manager or giving 3rd party apps full access to your data.

> **Turkish:** Neden veri güvenliğinizi reklamlı veya şüpheli 3. taraf uygulamalarla tehlikeye atasınız? Android'in kendi içinde zaten sade, güvenli ve reklamsız bir dosya yöneticisi var. Bu araç, üreticiler tarafından gizlenen bu orijinal deneyime ulaşmanız için en pratik ve güvenli yoldur.

## ⚠️ Challenges & Known Issues (ZUI Specific)

Due to the strict OS-level policies of **Lenovo ZUI**, some technical hurdles remain:
1.  **Splash Screen:** Could not bypass the momentary splash screen animation.
2.  **Direct Deep-linking:** Direct navigation to specific subdirectories (like Documents) is restricted by ZUI.
3.  **Multiple Instances:** Could not prevent the system from opening multiple instances of the file manager in the background.

**Contributions Welcome:** If you have any ideas, suggestions, or code snippets to overcome these manufacturer-specific restrictions, please feel free to open an issue or submit a pull request!

## 📄 License

This project is licensed under the MIT License.

---
**Developed by Anton Wise, 2026.**
