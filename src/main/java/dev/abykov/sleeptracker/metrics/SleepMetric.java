package dev.abykov.sleeptracker.metrics;

import dev.abykov.sleeptracker.model.SleepAnalysisResult;
import dev.abykov.sleeptracker.model.SleepSession;

import java.util.List;

public interface SleepMetric<T> {

    String description();

    SleepAnalysisResult<T> analyze(List<SleepSession> sessions);
}
