# Sleep Tracker Analyzer

Sleep Tracker Analyzer is a Java application for analyzing personal sleep logs and calculating sleep-related metrics.

## Features

Currently supported metrics:

* Total sleep sessions
* Minimum sleep duration
* Maximum sleep duration
* Average sleep duration
* Bad quality session count
* Sleepless nights detection
* Chronotype classification (owl, lark, pigeon)

## Sleep Log Format

Sleep sessions are loaded from a text file where each line represents a single sleep session.

Format:

```text
<start datetime>;<end datetime>;<sleep quality>
```

Example:

```text
01.10.25 23:15;02.10.25 07:30;GOOD
02.10.25 23:50;03.10.25 06:40;NORMAL
03.10.25 14:10;03.10.25 15:00;NORMAL
03.10.25 23:40;04.10.25 08:00;BAD
05.10.25 00:10;05.10.25 06:20;GOOD
05.10.25 13:30;05.10.25 14:15;NORMAL
```

Where:

* `start datetime` — sleep start date and time (`dd.MM.yy HH:mm`)
* `end datetime` — sleep end date and time (`dd.MM.yy HH:mm`)
* `sleep quality` — one of:

    * `GOOD`
    * `NORMAL`
    * `BAD`

## Build

```bash
./gradlew build
```

## Run

```bash
./gradlew run
```

## Run Tests

```bash
./gradlew test
```

## Project Structure

```text
src/main/java
├── metrics
├── model
├── parser
└── util
```

## Roadmap

* Improve sleep timeline analysis
* Sleep regularity metrics
* Sleep efficiency calculation
* Sleep debt estimation
* Report generation
* Data visualization

## Technologies

* Java 21
* Gradle
* JUnit 5
