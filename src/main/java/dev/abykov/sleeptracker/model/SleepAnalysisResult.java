package dev.abykov.sleeptracker.model;

public record SleepAnalysisResult<T>(
        String description,
        T value
) {
}
