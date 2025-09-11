@echo off
echo Starting StudyNest Application...
echo.

REM Check if Maven wrapper exists
if exist "mvnw.cmd" (
    echo Using Maven wrapper...
    mvnw.cmd spring-boot:run
) else (
    REM Check if Maven is available
    where mvn >nul 2>nul
    if %ERRORLEVEL% EQU 0 (
        echo Using system Maven...
        mvn spring-boot:run
    ) else (
        echo Maven not found. Please install Maven or use Maven wrapper.
        echo Run: mvnw.cmd spring-boot:run
        pause
        exit /b 1
    )
)

echo.
echo Application started at http://localhost:8080
echo Press any key to exit...
pause