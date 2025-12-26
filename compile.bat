@echo off
REM Batch script to compile and run the Quiz Management System

echo.
echo ================================================
echo Quiz Management System - Compiler
echo ================================================
echo.

REM Check if Java is installed
java -version >nul 2>&1
if errorlevel 1 (
    echo Error: Java is not installed or not in PATH
    pause
    exit /b 1
)

REM Compile all Java files
echo Compiling Java files...
javac *.java

if errorlevel 1 (
    echo.
    echo Error: Compilation failed!
    pause
    exit /b 1
)

echo.
echo ================================================
echo Compilation successful!
echo ================================================
echo.

REM Ask if user wants to run the application
echo Do you want to run the application now? (Y/N)
set /p choice=

if /i "%choice%"=="Y" (
    echo.
    echo Starting Quiz Management System...
    echo.
    java Main
) else (
    echo.
    echo To run the application later, use: java Main
    echo.
)

pause
