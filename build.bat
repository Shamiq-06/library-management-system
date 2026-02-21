@echo off
echo ========================================
echo Building Library Management System
echo ========================================
echo.
echo Cleaning and building project...
echo.

mvn clean install

echo.
echo ========================================
echo Build Complete!
echo ========================================
echo.
echo To run the application, execute: run.bat
echo Or use: mvn spring-boot:run
echo.

pause
