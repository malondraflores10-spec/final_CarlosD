# Visual Studio Companion App

This folder contains a separate .NET MAUI Android companion app for presenting the inventory assignment from Visual Studio on Windows.

The root project remains the canonical native Android Java/XML implementation. This companion app mirrors the same required behavior so a Visual Studio demo can be recorded honestly.

## Open the Project

1. Install Visual Studio 2022.
2. In the Visual Studio Installer, enable the `.NET Multi-platform App UI development` workload.
3. Open `ProyectoFinalCarlosD.VisualStudio.sln` from this folder.
4. Select an Android emulator or connected Android device.
5. Press Visual Studio's Run button.

Open this solution file:

```text
visual-studio/ProyectoFinalCarlosD.VisualStudio.sln
```

Do not open the repository root for the Visual Studio demo.

## Demo Accounts

| Username | Password |
| --- | --- |
| `admin` | `admin123` |
| `demo` | `demo123` |

## Demo Flow

1. Log in with `admin` / `admin123`.
2. Open `INVENTORY`.
3. Confirm `Inventory records: 3`.
4. Save one inventory item.
5. Confirm the count changes to `Inventory records: 4`.
6. Return to the menu.
7. Open `USERS`.
8. Save a new user.
9. Return to login and verify the new user can sign in.

## Implementation Notes

- UI: .NET MAUI XAML pages.
- Target: Android only.
- Database: local SQLite file named `Inventario.db`.
- Passwords: salted PBKDF2 hashes.
- Seed inventory count: `3` on a fresh install.

If the inventory count is not `3` at the start of a recording, uninstall the app from the emulator or clear the app data, then run it again from Visual Studio.
