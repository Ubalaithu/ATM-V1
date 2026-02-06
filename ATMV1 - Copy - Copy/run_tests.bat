@echo off
REM Test Runner for ATM System
REM This script compiles and runs all unit and integration tests

echo.
echo ========== ATM SYSTEM TEST SUITE ==========
echo.

REM Check if junit4 library exists
if not exist "lib\junit-4.13.jar" (
    echo [ERROR] JUnit library not found in lib folder
    echo Please download junit-4.13.jar and hamcrest-core-1.3.jar
    echo and place them in the lib folder
    echo.
    echo Download from:
    echo - https://github.com/junit-team/junit4/releases
    echo.
    pause
    exit /b 1
)

echo [1] Compiling source code...
javac -d bin src\Main.java src\model\*.java src\repository\*.java src\Service\*.java
if errorlevel 1 (
    echo [ERROR] Source compilation failed
    pause
    exit /b 1
)
echo [OK] Source code compiled

echo.
echo [2] Compiling unit tests...
javac -d bin -cp bin;lib\junit-4.13.jar;lib\hamcrest-core-1.3.jar src\*Test.java
if errorlevel 1 (
    echo [ERROR] Test compilation failed
    pause
    exit /b 1
)
echo [OK] Tests compiled

echo.
echo [3] Running Unit Tests...
echo.

echo === AccountTest ===
java -cp bin;lib\junit-4.13.jar;lib\hamcrest-core-1.3.jar org.junit.runner.JUnitCore AccountTest

echo.
echo === UserTest ===
java -cp bin;lib\junit-4.13.jar;lib\hamcrest-core-1.3.jar org.junit.runner.JUnitCore UserTest

echo.
echo === UserRepositoryTest ===
java -cp bin;lib\junit-4.13.jar;lib\hamcrest-core-1.3.jar org.junit.runner.JUnitCore UserRepositoryTest

echo.
echo === AuthenticationServiceTest ===
java -cp bin;lib\junit-4.13.jar;lib\hamcrest-core-1.3.jar org.junit.runner.JUnitCore AuthenticationServiceTest

echo.
echo [4] Running Integration Tests...
echo.

echo === ATMSystemIntegrationTest ===
java -cp bin;lib\junit-4.13.jar;lib\hamcrest-core-1.3.jar org.junit.runner.JUnitCore ATMSystemIntegrationTest

echo.
echo ========== TEST EXECUTION COMPLETE ==========
echo.
pause
