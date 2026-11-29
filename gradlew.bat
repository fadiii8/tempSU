@rem Gradle startup script for Windows
@echo off
setlocal
set DIRNAME=%~dp0
if "%DIRNAME%"=="" set DIRNAME=.
set CLASSPATH=%DIRNAME%gradle\wrapper\gradle-wrapper.jar
if not exist "%CLASSPATH%" (
    where gradle >nul 2>nul
    if %ERRORLEVEL%==0 (
        gradle %*
        exit /b %ERRORLEVEL%
    )
    echo ERROR: gradle\wrapper\gradle-wrapper.jar not found and system gradle is not in PATH.
    exit /b 1
)
"%JAVA_HOME%\bin\java.exe" -Xmx64m -Xms64m -Dorg.gradle.appname="gradlew" -classpath "%CLASSPATH%" org.gradle.wrapper.GradleWrapperMain %*
