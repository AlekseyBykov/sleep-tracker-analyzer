package dev.abykov.sleeptracker.analysis.chronotype;

import dev.abykov.sleeptracker.analysis.AbstractSleepMetric;
import dev.abykov.sleeptracker.model.Chronotype;
import dev.abykov.sleeptracker.model.SleepSession;

import java.time.LocalTime;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class ChronotypeMetric extends AbstractSleepMetric<Chronotype> {

    @Override
    public String description() {
        return "Chronotype";
    }

    @Override
    protected Chronotype calculate(List<SleepSession> sessions) {
        List<SleepSession> nightSessions = sessions.stream()
                .filter(SleepSession::isNightSleep)
                .toList();

        if (nightSessions.isEmpty()) {
            return Chronotype.UNKNOWN;
        }

        return determineDominantChronotype(
                countChronotypes(nightSessions)
        );
    }

    private Map<Chronotype, Long> countChronotypes(List<SleepSession> sessions) {
        return sessions.stream()
                .map(Chronotype::classify)
                .collect(
                        Collectors.groupingBy(
                                Function.identity(),
                                Collectors.counting()
                        )
                );
    }

    private Chronotype determineDominantChronotype(Map<Chronotype, Long> counts) {
        long maxCount = counts.values()
                .stream()
                .mapToLong(Long::longValue)
                .max()
                .orElse(0);

        long leaders = counts.values()
                .stream()
                .filter(count -> count == maxCount)
                .count();

        if (leaders > 1) {
            return Chronotype.PIGEON;
        }

        return counts.entrySet()
                .stream()
                .filter(entry -> entry.getValue() == maxCount)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(Chronotype.UNKNOWN);
    }
}
