@echo off
echo Compiling College Canteen Food Ordering System...

REM Create bin directory if it doesn't exist
if not exist bin mkdir bin

REM Compile Java files
javac -cp ".;lib/mysql-connector-j-9.3.0.jar" -d bin src/config/*.java src/model/*.java src/dao/*.java src/Main.java

if %errorlevel% equ 0 (
    echo Compilation successful!
    echo To run the application, use: run.bat
) else (
    echo Compilation failed! Please check for errors.
)
pause
