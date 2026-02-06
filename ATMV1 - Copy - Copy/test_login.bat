@echo off
REM Test batch file to verify login functionality
setlocal enabledelayedexpansion

echo.
echo ========== ATM LOGIN TEST ==========
echo Current directory: %cd%
echo.
echo Checking if files exist...
if exist "src\Resources\accounts.json" (
    echo [OK] accounts.json found
) else (
    echo [ERROR] accounts.json NOT found
    pause
    exit /b 1
)

if exist "run.bat" (
    echo [OK] run.bat found
) else (
    echo [ERROR] run.bat NOT found
)

echo.
echo Account credentials available:
echo - Username: user1, Password: pass1
echo - Username: test, Password: test
echo.
echo Starting ATM System...
echo.

java -cp bin Main
