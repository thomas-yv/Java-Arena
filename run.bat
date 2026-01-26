@echo off
setlocal enabledelayedexpansion
chcp 65001

:: CONFIG
set LIB_DIR=lib
set TARGET_DIR=target
set SRC_DIR=src

:: Avoid no target folder
if not exist "%TARGET_DIR%" mkdir "%TARGET_DIR%"

:: List every java file to compile
(for /r "%SRC_DIR%" %%f in (*.java) do (
    set "filepath=%%f"
    set "filepath=!filepath:\=/!"
    echo "!filepath!"
)) > sources.txt

:: Build classpath from libs
set CP=.

for %%f in (%LIB_DIR%\*.jar) do (
    set CP=!CP!;%%f
)

:: Compile java files
javac -cp "!CP!" -d "%TARGET_DIR%" @sources.txt

:: Check for any error
if %errorlevel% neq 0 (
    echo Compilation failed.
    pause
    exit /b %errorlevel%
)

:: Clean sources list
del sources.txt

:: Run the program with classpath including libs
java -cp "%TARGET_DIR%!CP:~1!" Main %*
