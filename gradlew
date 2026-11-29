#!/bin/sh
# Gradle start up script for POSIX generated for tempSU
APP_HOME=$(cd "$(dirname "$0")" && pwd -P)
CLASSPATH=$APP_HOME/gradle/wrapper/gradle-wrapper.jar
if [ ! -f "$CLASSPATH" ]; then
    if command -v gradle >/dev/null 2>&1; then
        exec gradle "$@"
    fi
    echo "ERROR: gradle/wrapper/gradle-wrapper.jar not found and system 'gradle' is not in PATH." >&2
    echo "Run 'gradle wrapper' once or open the project in Android Studio." >&2
    exit 1
fi
exec "${JAVA_HOME:-/usr}/bin/java" -Xmx64m -Xms64m -Dorg.gradle.appname="gradlew" -classpath "$CLASSPATH" org.gradle.wrapper.GradleWrapperMain "$@"
