package dev.abykov.sleeptracker.analysis.chronotype;

import dev.abykov.sleeptracker.analysis.AbstractSleepMetric;
import dev.abykov.sleeptracker.model.Chronotype;
import dev.abykov.sleeptracker.model.SleepSession;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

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

        Map<Chronotype, Integer> chronotypes = countChronotypes(nightSessions);

        return determineDominantChronotype(chronotypes);
    }

    private Map<Chronotype, Integer> countChronotypes(List<SleepSession> sessions) {
        Map<Chronotype, Integer> counts = new EnumMap<>(Chronotype.class);

        for (SleepSession session : sessions) {
            if (!session.isNightSleep()) {
                continue;
            }

            Chronotype chronotype = Chronotype.classify(session);

            counts.merge(
                    chronotype,
                    1,
                    Integer::sum
            );
        }
        return counts;
    }

    private Chronotype determineDominantChronotype(Map<Chronotype, Integer> counts) {
        Chronotype dominantChronotype = Chronotype.UNKNOWN;
        int maxCount = 0;
        boolean hasTie = false;

        for (Map.Entry<Chronotype, Integer> entry : counts.entrySet()) {
            int count = entry.getValue();

            if (count > maxCount) {
                dominantChronotype = entry.getKey();
                maxCount = count;
                hasTie = false;
            } else if (count == maxCount) {
                hasTie = true;
            }
        }

        if (hasTie) {
            return Chronotype.PIGEON;
        }

        return dominantChronotype;
    }
}
