@echo off
setlocal

set APP_ID=com.alondra.proyectofinalcarlosd
set MAIN_ACTIVITY=.ui.LoginActivity
set APK_PATH=app\build\outputs\apk\debug\app-debug.apk

where gradlew.bat >nul 2>nul
if exist gradlew.bat (
  set GRADLE_CMD=gradlew.bat
) else (
  set GRADLE_CMD=gradle
)

echo.
echo ==^> Building debug APK
call %GRADLE_CMD% assembleDebug
if errorlevel 1 exit /b %errorlevel%

where adb >nul 2>nul
if errorlevel 1 (
  echo.
  echo Build passed, but adb was not found.
  echo Open the project in Android Studio, start an emulator, then run this file again.
  exit /b 0
)

echo.
echo ==^> Installing and launching app
adb install -r "%APK_PATH%"
if errorlevel 1 exit /b %errorlevel%

adb shell am start -n "%APP_ID%/%MAIN_ACTIVITY%"

echo.
echo App is running.
echo Test logins:
echo   admin / admin123
echo   demo  / demo123
echo.
echo Expected first Inventory screen state:
echo   Inventory records: 3
