package dev.abykov.sleeptracker.analysis;

import dev.abykov.sleeptracker.analysis.chronotype.ChronotypeMetric;
import dev.abykov.sleeptracker.analysis.metrics.*;
import dev.abykov.sleeptracker.analysis.night.SleeplessNightsMetric;

import java.util.List;

public final class MetricRegistry {

    private MetricRegistry() {
    }

    public static List<SleepMetric<?>> createDefault() {
        return List.of(
                new SessionCountMetric(),
                new MinDurationMetric(),
                new MaxDurationMetric(),
                new AverageDurationMetric(),
                new BadQualityCountMetric(),
                new SleeplessNightsMetric(),
                new ChronotypeMetric()
        );
    }
}
