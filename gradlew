#!/bin/sh
# Requires gradle/wrapper/gradle-wrapper.jar
# Create it with: gradle wrapper --gradle-version 8.11.1

APP_HOME=$(cd "$(dirname "$0")" && pwd -P)
JAR="$APP_HOME/gradle/wrapper/gradle-wrapper.jar"

if [ ! -f "$JAR" ]; then
  echo "Missing $JAR"
  echo "Run: gradle wrapper --gradle-version 8.11.1"
  exit 1
fi

if [ -n "$JAVA_HOME" ] && [ -x "$JAVA_HOME/bin/java" ]; then
  JAVACMD="$JAVA_HOME/bin/java"
else
  JAVACMD=java
fi

exec "$JAVACMD" -Xmx64m -Xms64m $JAVA_OPTS $GRADLE_OPTS \
  -classpath "$JAR" \
  org.gradle.wrapper.GradleWrapperMain \
  "$@"
