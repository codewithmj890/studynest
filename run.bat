@echo off
echo Starting StudyNest Application...
echo.

REM Check if Maven is available
where mvn >nul 2>nul
if %ERRORLEVEL% EQU 0 (
    echo Using Maven to run the application...
    mvn spring-boot:run
) else (
    echo Maven not found. Trying to compile and run manually...
    
    REM Try to find Java
    where java >nul 2>nul
    if %ERRORLEVEL% NEQ 0 (
        echo Java not found in PATH. Please install Java and Maven.
        pause
        exit /b 1
    )
    
    echo Compiling application...
    javac -cp "target\classes;target\dependency\*" src\main\java\com\studynest\demo\*.java
    
    if %ERRORLEVEL% EQU 0 (
        echo Running application...
        java -cp "target\classes;target\dependency\*" com.studynest.demo.StudyNestApplication
    ) else (
        echo Compilation failed. Please install Maven and run: mvn spring-boot:run
        pause
    )
)

pause