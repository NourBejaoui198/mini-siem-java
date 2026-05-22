public class StatisticsManager {

    private int totalLogs;

    private int totalAlerts;

    public StatisticsManager() {

        totalLogs = 0;

        totalAlerts = 0;
    }

    public void incrementLogs() {

        totalLogs++;
    }

    public void incrementAlerts() {

        totalAlerts++;
    }

    public void displayStatistics() {

        System.out.println(
                "\n======= STATISTIQUES =======");

        System.out.println(
                "Logs analysés : "
                        + totalLogs);

        System.out.println(
                "Alertes générées : "
                        + totalAlerts);
    }
}