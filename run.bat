@echo off
cd /d "%~dp0"

echo Compiling Java files...
javac *.java
if errorlevel 1 (
    echo Compilation failed.
    pause
    exit /b 1
)

echo Running StreamText...
java StreamText
if errorlevel 1 (
    echo Program failed to run.
    pause
    exit /b 1
)

echo Opening Extended Streaming History.txt...
start "" "Extended Streaming History.txt"