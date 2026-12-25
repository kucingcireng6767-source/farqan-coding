# iROS Launcher

A lightweight Android shortcut launcher for the official Roblox app and Roblox web pages.

## What it does
- Opens the installed official Roblox app.
- Opens official Roblox pages for Friends, Profile, Avatar, and Marketplace.
- Uses no background service, overlay, accessibility service, task killer, or account credential storage.

## Important limitation
iROS does not change Roblox graphics settings, game rendering, memory use, or network performance. The actual game runs in the official Roblox app. This launcher only keeps its own footprint small.

## Build
GitHub Actions builds a debug APK on every push to `main` and on manual workflow dispatch. Download the `iROS-debug-apk` artifact from the successful Actions run.

Minimum Android version: Android 11 (API 30).
