import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        AlertManager alertManager = new AlertManager();
        StatisticsManager statisticsManager = new StatisticsManager();

        List<String> logs = new ArrayList<>();

        try {


        while (true) {

            System.out.println("\n========= MINI SIEM =========");
            System.out.println("1. Charger les logs");
            System.out.println("2. Analyser les logs");
            System.out.println("3. Afficher les alertes");
            System.out.println("4. Afficher les statistiques");
            System.out.println("5. Exporter les alertes");
            System.out.println("6. Quitter");

            System.out.print("\nChoix : ");

            int choice = scanner.nextInt();

            switch (choice) {

                case 1:

                    logs = LogReader.readLogs("logs/logs.txt");

                    System.out.println(
                            logs.size() + " logs chargés.");

                    break;

                case 2:

                    AttackDetector analyzer =
                            new AttackDetector(
                                    logs,
                                    alertManager,
                                    statisticsManager
                            );

                    analyzer.analyze();

                    System.out.println("Analyse terminée.");

                    break;

                case 3:

                    alertManager.displayAlerts();

                    break;

                case 4:

                    statisticsManager.displayStatistics();

                    break;

                case 5:

                    alertManager.exportAlerts(
                            "alerts/alerts.txt");

                    break;

                case 6:

                    System.out.println("Fermeture...");
                    System.exit(0);

                default:

                    System.out.println("Choix invalide.");
            }
        }
        }catch (Exception e){
            System.out.printf(e.getMessage());
        }
    }
}