package dev.abykov.sleeptracker.analysis;

import dev.abykov.sleeptracker.analysis.chronotype.ChronotypeFunction;
import dev.abykov.sleeptracker.analysis.metrics.*;
import dev.abykov.sleeptracker.analysis.night.SleeplessNightsFunction;

import java.util.List;

public final class AnalysisRegistry {

    private AnalysisRegistry() {
    }

    public static List<SleepFunction<?>> createDefault() {
        return List.of(
                new SessionCountFunction(),
                new MinDurationFunction(),
                new MaxDurationFunction(),
                new AverageDurationFunction(),
                new BadQualityCountFunction(),
                new SleeplessNightsFunction(),
                new ChronotypeFunction()
        );
    }
}
