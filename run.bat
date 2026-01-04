@echo off
REM MediTrack - Compile and Run Script for Windows

echo ========================================
echo     MediTrack Build ^& Run Script
echo ========================================
echo.

REM Clean previous build
echo Cleaning previous build...
if exist out rmdir /s /q out
mkdir out

REM Compile
echo Compiling MediTrack...
javac -d out -sourcepath src\main\java src\main\java\com\airtribe\meditrack\**\*.java

if %ERRORLEVEL% EQU 0 (
    echo [SUCCESS] Compilation successful!
    echo.
    
    REM Check for command line argument
    if "%1"=="test" (
        echo Running test suite...
        echo.
        java -cp out com.airtribe.meditrack.test.TestRunner
    ) else (
        echo Running MediTrack application...
        echo.
        java -cp out com.airtribe.meditrack.Main
    )
) else (
    echo [ERROR] Compilation failed!
    exit /b 1
)
