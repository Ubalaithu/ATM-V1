@echo off
cd /d %~dp0
echo Current directory: %cd%
echo Compiling...
javac -d bin src\Main.java src\model\*.java src\repository\*.java src\Service\*.java
if errorlevel 1 (
    echo Compilation failed!
    pause
    exit /b 1
)
echo Compilation successful!
echo Starting ATM System...
echo.
java -cp bin Main
pause
