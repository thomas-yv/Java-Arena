@echo off
setlocal enabledelayedexpansion
chcp 65001

:: Create target directory if it doesn't exist
if not exist "target" mkdir "target"

:: List every java files to compile
(for /r "src" %%f in (*.java) do (
    set "filepath=%%f"
    set "filepath=!filepath:\=/!"
    echo "!filepath!"
)) > sources.txt

:: Compile java files
javac -d target @sources.txt

:: Check for any error
if %errorlevel% neq 0 (
    echo Compilation failed.
    pause
    exit /b %errorlevel%
)

:: Clean and run
del sources.txt
java -cp target Main
