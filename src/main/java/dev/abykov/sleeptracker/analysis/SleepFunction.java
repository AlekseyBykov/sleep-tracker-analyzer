package dev.abykov.sleeptracker.analysis;

import dev.abykov.sleeptracker.model.SleepAnalysisResult;
import dev.abykov.sleeptracker.model.SleepSession;

import java.util.List;

public interface SleepFunction {

    SleepAnalysisResult analyze(List<SleepSession> sessions);
}
