# Visual Studio Demo Script

Use this script when recording the app from Visual Studio on Windows.

## Setup

1. Open Visual Studio 2022.
2. Open `visual-studio/ProyectoFinalCarlosD.VisualStudio.sln`.
3. Confirm the `.NET Multi-platform App UI development` workload is installed.
4. Select an Android emulator or connected Android device.
5. Press Run.

Do not open the repository root for this recording. The root project is the Java/XML Android implementation. The `visual-studio/` solution is the .NET MAUI companion version for the Visual Studio demo.

## Opening Line

"This is the Visual Studio companion version of the inventory app. It follows the same assignment requirements: Login, Menu, Inventory, Users, and a local SQLite database named `Inventario.db`."

## Demo Steps

1. Show the solution open in Visual Studio.
   - Show that the opened file is `visual-studio/ProyectoFinalCarlosD.VisualStudio.sln`.

2. Run the app.
   - Select the Android emulator or device.
   - Press Visual Studio's Run button.

3. Log in.
   - Username: `admin`
   - Password: `admin123`
   - Press `LOGIN`.

4. Show Menu.
   - Point out `INVENTORY`, `USERS`, and `EXIT`.

5. Open Inventory.
   - Press `INVENTORY`.
   - Confirm the screen shows `Inventory records: 3` on a fresh install.

6. Save a new item.
   - UPC: `000111223001`
   - Description: `Demo Save`
   - Units: `4`
   - Price: `7.25`
   - Size: `Box`
   - Press `SAVE ITEM`.
   - Confirm the count changes to `Inventory records: 4`.

7. Return to Menu.
   - Press `GO BACK`.

8. Add a user.
   - Press `USERS`.
   - Name: `Test User`
   - Username: `testuser`
   - Password: `test123`
   - Press `SAVE USER`.

9. Verify the new user.
   - Press `GO BACK`.
   - Press `EXIT`.
   - Log in with `testuser` / `test123`.
   - Confirm the Menu opens.

## Closing Line

"The demo is running from Visual Studio, and the app data is stored locally in SQLite using `Inventario.db`."

## Reset Before Recording

If `Inventory records: 3` does not appear at the start:

1. Stop the app.
2. Uninstall the app from the emulator or clear the app data.
3. Run again from Visual Studio.
