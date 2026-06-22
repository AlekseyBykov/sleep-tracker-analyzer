package dev.abykov.sleeptracker.parser;

import dev.abykov.sleeptracker.model.SleepQuality;
import dev.abykov.sleeptracker.model.SleepSession;
import dev.abykov.sleeptracker.util.Logger;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public final class SleepLogReader {

    private static final int START_INDEX = 0;
    private static final int END_INDEX = 1;
    private static final int QUALITY_INDEX = 2;

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("dd.MM.yy HH:mm");

    private SleepLogReader() {
    }

    public static List<SleepSession> read(Path path) throws IOException {
        Logger.info("Reading sleep log: " + path);

        List<SleepSession> sessions = new ArrayList<>();

        try (BufferedReader reader = Files.newBufferedReader(path)) {
            String line;
            while ((line = reader.readLine()) != null) {
                sessions.add(parseLine(line));
            }
        }
        return sessions;
    }

    private static SleepSession parseLine(String line) {
        String[] parts = line.split(";");

        if (parts.length != 3) {
            throw new IllegalArgumentException(
                    "Invalid sleep log entry: " + line
            );
        }

        String startText = parts[START_INDEX];
        String endText = parts[END_INDEX];
        String qualityText = parts[QUALITY_INDEX];

        return new SleepSession(
                LocalDateTime.parse(startText, FORMATTER),
                LocalDateTime.parse(endText, FORMATTER),
                SleepQuality.valueOf(qualityText)
        );
    }
}
