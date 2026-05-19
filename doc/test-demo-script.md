# Test and Demo Script

Use this script to demonstrate the inventory app and verify the core assignment requirements.

## Audience

This demo is intended for a project owner, class reviewer, or teammate who needs to see that the app matches the project PDF:

- Login screen
- Menu screen
- Inventory item entry
- User creation
- SQLite persistence through `Inventario.db`

For a Visual Studio-specific recording, use [`visual-studio-demo-script.md`](visual-studio-demo-script.md).

## Demo Setup

Before the demo:

1. Open the repository in Android Studio.
2. Confirm an Android emulator or Android device is available.
3. Build and run the app from Android Studio, or use the helper for the current operating system.

macOS:

```bash
./run.sh
```

Windows:

```cmd
run.cmd
```

The Windows helper assumes Android Studio has already installed the Android SDK and that an emulator or Android device is available.

## Demo Accounts

Use either account:

| Username | Password |
| --- | --- |
| `admin` | `admin123` |
| `demo` | `demo123` |

These accounts are seed data for prototype testing only.

## Talk Track

1. Start at the Login screen.
   - Say: "The app starts at the Login screen, as required by the assignment."
   - Enter `admin` / `admin123`.
   - Press `LOGIN`.

2. Show the Menu screen.
   - Say: "After a successful login, the user reaches the Menu screen."
   - Point out the `INVENTORY`, `USERS`, and `EXIT` actions.

3. Open Inventory.
   - Press `INVENTORY`.
   - Say: "The Inventory screen collects UPC, description, units, price, and size."
   - Confirm the screen shows `Inventory records: 3` on a fresh install.

4. Save a test inventory item.
   - UPC: `000111223001`
   - Description: `Demo Save`
   - Units: `4`
   - Price: `7.25`
   - Size: `Box`
   - Press `SAVE ITEM`.
   - Confirm the count changes to `Inventory records: 4`.

5. Return to Menu.
   - Press `GO BACK`.
   - Say: "The Go Back action returns the user to the Menu screen."

6. Open Users.
   - Press `USERS`.
   - Say: "The Users screen allows adding a new local user."

7. Save a test user.
   - Name: `Test User`
   - Username: `testuser`
   - Password: `test123`
   - Press `SAVE USER`.
   - Confirm the form clears after saving.

8. Optional login check.
   - Exit or restart the app.
   - Log in with `testuser` / `test123`.
   - Confirm the Menu screen opens.

## Acceptance Checklist

The demo passes when all of these are true:

- Login succeeds with a seeded user.
- Login rejects incorrect credentials.
- Menu screen appears after valid login.
- Inventory screen shows seed inventory records.
- Saving an inventory item increases the record count.
- Users screen saves a new user.
- Newly created user can log in.
- App remains local and uses SQLite, not a remote service.

## Troubleshooting

If `Inventory records: 3` does not appear on first launch:

1. Clear app data from Android settings, or uninstall and reinstall the app.
2. Relaunch the app and log in again.

If the macOS build fails on an external drive with resource errors mentioning `._*` files:

1. Use `./run.sh`.
2. The script builds from a clean temporary mirror to avoid AppleDouble files.

If Windows cannot find `adb`:

1. Open Android Studio.
2. Install Android SDK Platform Tools.
3. Start an emulator or connect an Android device.
4. Run `run.cmd` again.

If Windows cannot build from `run.cmd`:

1. Open the project in Android Studio.
2. Let Gradle sync finish.
3. Use Android Studio's Run button for the first run.
4. Retry `run.cmd` after the first successful IDE build.

## Notes for Windows

The root project is a native Android Java/XML project. Android Studio is the recommended IDE for that implementation.

For a Visual Studio demo, open `visual-studio/ProyectoFinalCarlosD.VisualStudio.sln`. That companion app is a separate .NET MAUI Android version of the same assignment flow.
