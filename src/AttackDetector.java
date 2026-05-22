import java.util.*;
import java.util.regex.*;

public class AttackDetector {

    private List<String> logs;

    private AlertManager alertManager;

    private StatisticsManager statisticsManager;

    private Map<String, Integer> failedLogins;

    private Map<String, Integer> requestCounter;

    public AttackDetector(
            List<String> logs,
            AlertManager alertManager,
            StatisticsManager statisticsManager
    ) {

        this.logs = logs;

        this.alertManager = alertManager;

        this.statisticsManager = statisticsManager;

        failedLogins = new HashMap<>();

        requestCounter = new HashMap<>();
    }

    public void analyze() {

        for (String log : logs) {

            statisticsManager.incrementLogs();

            String ip = extractIP(log);

            // -----------------------------
            // LOGIN FAILED
            // -----------------------------
            if (log.contains("LOGIN_FAILED")) {

                failedLogins.put(
                        ip,
                        failedLogins.getOrDefault(ip, 0) + 1
                );

                int count = failedLogins.get(ip);

                if (count >= 3) {

                    alertManager.addAlert(
                            new Alert(
                                    "BRUTE FORCE",
                                    ip,
                                    "HIGH",
                                    count +
                                            " tentatives échouées"
                            )
                    );

                    statisticsManager.incrementAlerts();
                }
            }

            // -----------------------------
            // SQL INJECTION
            // -----------------------------
            if (log.contains("SELECT")
                    || log.contains("DROP")
                    || log.contains("' OR '1'='1")) {

                alertManager.addAlert(
                        new Alert(
                                "SQL INJECTION",
                                ip,
                                "CRITICAL",
                                "Requête SQL suspecte"
                        )
                );

                statisticsManager.incrementAlerts();
            }

            // -----------------------------
            // XSS
            // -----------------------------
            if (log.contains("<script>")) {

                alertManager.addAlert(
                        new Alert(
                                "XSS ATTACK",
                                ip,
                                "HIGH",
                                "Code JavaScript détecté"
                        )
                );

                statisticsManager.incrementAlerts();
            }

            // -----------------------------
            // PORT SCAN
            // -----------------------------
            if (log.contains("PORT_SCAN")) {

                alertManager.addAlert(
                        new Alert(
                                "PORT SCAN",
                                ip,
                                "MEDIUM",
                                "Scan de ports détecté"
                        )
                );

                statisticsManager.incrementAlerts();
            }

            // -----------------------------
            // DDoS SIMPLE
            // -----------------------------
            requestCounter.put(
                    ip,
                    requestCounter.getOrDefault(ip, 0) + 1
            );

            if (requestCounter.get(ip) > 10) {

                alertManager.addAlert(
                        new Alert(
                                "POSSIBLE DDOS",
                                ip,
                                "CRITICAL",
                                "Trop de requêtes"
                        )
                );

                statisticsManager.incrementAlerts();
            }

            // -----------------------------
            // ADMIN ACCESS
            // -----------------------------
            if (log.contains("ADMIN_LOGIN")) {

                alertManager.addAlert(
                        new Alert(
                                "ADMIN ACCESS",
                                ip,
                                "INFO",
                                "Connexion administrateur"
                        )
                );

                statisticsManager.incrementAlerts();
            }
        }
    }

    private String extractIP(String log) {

        Pattern pattern = Pattern.compile(
                "\\b(?:\\d{1,3}\\.){3}\\d{1,3}\\b");

        Matcher matcher = pattern.matcher(log);

        if (matcher.find()) {

            return matcher.group();
        }

        return "UNKNOWN";
    }
}