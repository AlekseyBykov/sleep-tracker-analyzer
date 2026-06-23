package dev.abykov.sleeptracker.analysis.chronotype;

import dev.abykov.sleeptracker.analysis.AbstractSleepFunction;
import dev.abykov.sleeptracker.model.Chronotype;
import dev.abykov.sleeptracker.model.SleepSession;

import java.time.LocalTime;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class ChronotypeFunction extends AbstractSleepFunction<Chronotype> {

    @Override
    protected String description() {
        return "Chronotype";
    }

    @Override
    protected Chronotype calculate(List<SleepSession> sessions) {
        List<SleepSession> nightSessions = filterNightSessions(sessions);

        if (nightSessions.isEmpty()) {
            return Chronotype.UNKNOWN;
        }

        Map<Chronotype, Long> counts = countChronotypes(nightSessions);

        return determineDominantChronotype(counts);
    }

    private Chronotype classifyNight(SleepSession session) {
        if (isOwl(session)) {
            return Chronotype.OWL;
        }

        if (isLark(session)) {
            return Chronotype.LARK;
        }

        return Chronotype.PIGEON;
    }

    private List<SleepSession> filterNightSessions(List<SleepSession> sessions) {
        return sessions.stream()
                .filter(SleepSession::isNightSleep)
                .toList();
    }

    private Map<Chronotype, Long> countChronotypes(List<SleepSession> sessions) {
        return sessions.stream()
                .map(this::classifyNight)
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

    private boolean isOwl(SleepSession session) {
        return session.start().toLocalTime().isAfter(LocalTime.of(23, 0))
                && session.end().toLocalTime().isAfter(LocalTime.of(9, 0));
    }

    private boolean isLark(SleepSession session) {
        return session.start().toLocalTime().isBefore(LocalTime.of(22, 0))
                && session.end().toLocalTime().isBefore(LocalTime.of(7, 0));
    }
}
