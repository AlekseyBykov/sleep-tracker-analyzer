package dev.abykov.sleeptracker;

import dev.abykov.sleeptracker.analysis.AnalysisRegistry;
import dev.abykov.sleeptracker.analysis.SleepFunction;
import dev.abykov.sleeptracker.model.SleepAnalysisResult;
import dev.abykov.sleeptracker.model.SleepSession;
import dev.abykov.sleeptracker.parser.SleepLogReader;
import dev.abykov.sleeptracker.util.Logger;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

public class SleepTrackerApp {

    private static final Path SLEEP_LOG =
            Path.of("src/main/resources/sleep_log.txt");

    public static void main(String[] args) throws IOException {
        Logger.info("Sleep Tracker started.");

        List<SleepFunction<?>> functions = AnalysisRegistry.createDefault();

        Logger.info("Registered analysis functions: " + functions.size());

        List<SleepSession> sessions = readSleepSessions();

        printAnalysisResults(functions, sessions);
    }

    private static List<SleepSession> readSleepSessions() throws IOException {
        return SleepLogReader.read(SLEEP_LOG);
    }

    private static void printAnalysisResults(
            List<SleepFunction<?>> functions,
            List<SleepSession> sessions
    ) {
        functions.forEach(
                function -> {
                    SleepAnalysisResult<?> result = function.analyze(sessions);

                    System.out.printf(
                            "%-35s : %s%n",
                            function.description(),
                            result.value()
                    );
                });
    }
}
