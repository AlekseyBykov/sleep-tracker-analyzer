package dev.abykov.sleeptracker;

import dev.abykov.sleeptracker.analysis.MetricRegistry;
import dev.abykov.sleeptracker.analysis.SleepMetric;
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

        List<SleepMetric<?>> metrics = MetricRegistry.createDefault();

        Logger.info("Registered analysis metrics: " + metrics.size());

        List<SleepSession> sessions = readSleepSessions();

        printAnalysisResults(metrics, sessions);
    }

    private static List<SleepSession> readSleepSessions() throws IOException {
        return SleepLogReader.read(SLEEP_LOG);
    }

    private static void printAnalysisResults(
            List<SleepMetric<?>> metrics,
            List<SleepSession> sessions
    ) {
        metrics.forEach(
                metric -> {
                    SleepAnalysisResult<?> result = metric.analyze(sessions);

                    System.out.printf(
                            "%-35s : %s%n",
                            metric.description(),
                            result.value()
                    );
                });
    }
}
