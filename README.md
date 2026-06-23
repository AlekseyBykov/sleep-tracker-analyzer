## Sleep Tracker Analyzer

Sleep Tracker Analyzer is a Java application for analyzing sleep logs and generating sleep-related metrics.

Features:
- Session count
- Minimum sleep duration
- Maximum sleep duration
- Average sleep duration
- Bad quality session count
- Sleepless nights detection
- Chronotype classification

Build: `./gradlew build`

Run: `./gradlew run`

Test: `./gradlew test` 

## Example Sleep Log

```text
01.10.25 23:15;02.10.25 07:30;GOOD
02.10.25 23:50;03.10.25 06:40;NORMAL
03.10.25 14:10;03.10.25 15:00;NORMAL
03.10.25 23:40;04.10.25 08:00;BAD
05.10.25 00:10;05.10.25 06:20;GOOD
05.10.25 13:30;05.10.25 14:15;NORMAL
```

## Roadmap
- Timeline-based sleep analysis
- Generic analysis API
- Sleep efficiency metrics
- Sleep debt calculation
- Report generation

## Technologies

- Java 21
- Gradle
- JUnit 5
