@echo off
set GRADLE=%USERPROFILE%\.gradle\wrapper\dists\gradle-4.4.1-bin\26j3qfpm3ab1nagie0gv22dorp\gradle-4.4.1\bin\gradle.bat
if not exist "%GRADLE%" (
    echo Gradle 4.4.1 not found. Run: gradle wrapper --gradle-version 4.4.1
    exit /b 1
)
"%GRADLE%" build %*
