# ProyectoFinalCarlosD

Native Android prototype for an inventory application based on the project PDF in [`doc/proyecto-final-inventario.pdf`](doc/proyecto-final-inventario.pdf).

For a guided test flow, use [`doc/test-demo-script.md`](doc/test-demo-script.md).
For a Visual Studio recording flow, use [`doc/visual-studio-demo-script.md`](doc/visual-studio-demo-script.md).

## Project Goal

The app follows the assignment screens from the PDF:

- Login screen with username, password, version, and login action.
- Menu screen with Inventory, Users, and Exit actions.
- Inventory screen for UPC, description, units, price, and size.
- Users screen for creating additional local users.

The prototype uses a local SQLite database named `Inventario.db`.

## Current Prototype

- Platform: native Android
- Language: Java
- UI: XML layouts
- Package: `com.alondra.proyectofinalcarlosd`
- Persistence: SQLite via `SQLiteOpenHelper`
- Password handling: salted PBKDF2 hashes, not plaintext

Seed login for local testing:

- Username: `admin`
- Password: `admin123`

Additional demo login:

- Username: `demo`
- Password: `demo123`

Seed inventory data:

- Notebook, UPC `000111222333`, 12 units, `$3.49`
- Pencil Pack, UPC `000111222444`, 25 units, `$1.99`
- USB Cable, UPC `000111222555`, 8 units, `$6.99`

These seed records are for prototype validation only and should be changed before any real use.

## Visual Studio Companion

The root Android project is the canonical Java/XML implementation. The [`visual-studio/`](visual-studio/) folder contains a separate .NET MAUI Android companion app so the same assignment flow can be run from Visual Studio on Windows.

Use this only for the Visual Studio demo:

1. Install Visual Studio 2022 with the `.NET Multi-platform App UI development` workload.
2. Open [`visual-studio/ProyectoFinalCarlosD.VisualStudio.sln`](visual-studio/ProyectoFinalCarlosD.VisualStudio.sln).
3. Select an Android emulator or connected Android device.
4. Press Visual Studio's Run button.
5. Log in with `admin` / `admin123` or `demo` / `demo123`.

Do not open the repository root in Visual Studio for the MAUI demo. Open the solution under `visual-studio/`.

If the reviewer requires Android Java/XML source, present the root Android project as the source-of-truth implementation and the MAUI project as the Visual Studio companion version.

## Local Development

This repository is scaffolded for Android Studio or a local Android Gradle setup.

Recommended setup:

1. Install Android Studio or Android command-line tools.
2. Open this folder as a Gradle project.
3. Let Android Studio install the required Android SDK if prompted.
4. Build and run the `app` configuration on an emulator or Android device.

Command-line build, after Android tooling is installed:

```bash
./gradlew assembleDebug
```

The Gradle wrapper is included so teammates can build without installing a separate Gradle version.

## One-Command Local Run

On macOS, after Android Studio and the Android SDK are installed:

```bash
./run.sh
```

The macOS runner builds from a temporary APFS mirror because external drives can create AppleDouble `._*` files that break Android resource packaging.

On Windows, after Android Studio installs the Android SDK and an emulator/device is available:

```cmd
run.cmd
```

## M1 Local Test Checklist

Use this checklist for the first local run on an Apple Silicon Mac:

1. Install Android Studio or Android command-line tools.
2. Install an Android SDK platform compatible with `compileSdk 35`.
3. Create an emulator or connect an Android device with USB debugging enabled.
4. Open the repo folder in Android Studio.
5. Build and run the `app` configuration.
6. Log in with `admin` / `admin123` or `demo` / `demo123`.
7. Open Inventory and confirm the screen shows `Inventory records: 3`.
8. Save a new item and confirm the count increments.
9. Open Users, create a new user, then log in with that user.

If the app was installed before this seed data existed, clear the app data or uninstall/reinstall it so SQLite runs the first-launch seed path again.

## Notes for Windows

The native Java/XML project should be opened with Android Studio. The Visual Studio companion app should be opened with [`visual-studio/ProyectoFinalCarlosD.VisualStudio.sln`](visual-studio/ProyectoFinalCarlosD.VisualStudio.sln).

## Repository Notes

Private collaboration notes belong in `TODO_NOTES.md`. That file is intentionally not tracked.
