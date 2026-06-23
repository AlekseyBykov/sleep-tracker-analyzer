package dev.abykov.sleeptracker.analysis.night;

import dev.abykov.sleeptracker.analysis.AbstractSleepFunction;
import dev.abykov.sleeptracker.model.SleepSession;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class SleeplessNightsFunction extends AbstractSleepFunction<Long> {

    @Override
    protected String description() {
        return "Sleepless nights";
    }

    @Override
    protected Long calculate(List<SleepSession> sessions) {
        if (sessions.isEmpty()) {
            return 0L;
        }

        Set<LocalDate> coveredNights = collectCoveredNights(sessions);

        LocalDate firstNight = determineFirstNight(sessions);

        LocalDate lastNight = determineLastNight(sessions);

        long totalNights = countNights(firstNight, lastNight);

        long sleeplessNights = totalNights - coveredNights.size();

        return sleeplessNights;
    }

    private Set<LocalDate> collectCoveredNights(List<SleepSession> sessions) {
        return sessions.stream()
                .flatMap(this::nightsWithSleep)
                .collect(Collectors.toSet());
    }

    private Stream<LocalDate> nightsWithSleep(SleepSession session) {
        LocalDate startDate = session.start().toLocalDate();
        return Stream.of(
                        startDate,
                        startDate.plusDays(1)
                )
                .filter(date ->
                        intersectsNightWindow(
                                session,
                                date
                        ));
    }

    private boolean intersectsNightWindow(
            SleepSession session,
            LocalDate date
    ) {
        LocalDateTime nightStart = date.atStartOfDay();
        LocalDateTime nightEnd = date.atTime(6, 0);

        return session.intersects(nightStart, nightEnd);
    }

    private LocalDate determineFirstNight(List<SleepSession> sessions) {
        SleepSession first = sessions.getFirst();

        LocalDate date = first.start().toLocalDate();

        if (first.start().getHour() >= 12
                && first.end().toLocalDate().isAfter(date)) {
            return date.plusDays(1);
        }

        return date;
    }

    private LocalDate determineLastNight(List<SleepSession> sessions) {
        SleepSession last = sessions.get(sessions.size() - 1);
        return last.end().toLocalDate();
    }

    private long countNights(LocalDate firstNight, LocalDate lastNight) {
        Period period = Period.between(firstNight, lastNight);
        return period.getDays() + 1;
    }
}
