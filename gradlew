#!/bin/sh
# Gradle start script – requires gradle/wrapper/gradle-wrapper.jar
# Generate with: gradle wrapper --gradle-version 8.11.1

APP_HOME=$(cd "$(dirname "$0")" && pwd -P)
CLASSPATH=$APP_HOME/gradle/wrapper/gradle-wrapper.jar

if [ -n "$JAVA_HOME" ]; then
  JAVACMD=$JAVA_HOME/bin/java
else
  JAVACMD=java
fi

if [ ! -f "$CLASSPATH" ]; then
  echo "Missing gradle-wrapper.jar. Run: gradle wrapper --gradle-version 8.11.1" >&2
  exit 1
fi

exec "$JAVACMD" -Xmx64m -Xms64m $JAVA_OPTS $GRADLE_OPTS \
  -classpath "$CLASSPATH" \
  org.gradle.wrapper.GradleWrapperMain \
  "$@"
