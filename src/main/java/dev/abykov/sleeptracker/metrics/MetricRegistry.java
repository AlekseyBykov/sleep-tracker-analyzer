package dev.abykov.sleeptracker.metrics;

import dev.abykov.sleeptracker.metrics.chronotype.ChronotypeMetric;
import dev.abykov.sleeptracker.metrics.metrics.*;
import dev.abykov.sleeptracker.metrics.night.SleeplessNightsMetric;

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
