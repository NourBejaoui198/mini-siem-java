import java.io.*;
import java.util.*;

public class AlertManager {

    private List<Alert> alerts;

    public AlertManager() {

        alerts = new ArrayList<>();
    }

    public void addAlert(Alert alert) {

        alerts.add(alert);
    }

    public void displayAlerts() {

        System.out.println("\n======= ALERTES =======");

        if (alerts.isEmpty()) {

            System.out.println("Aucune alerte.");

            return;
        }

        for (Alert alert : alerts) {

            System.out.println(alert);
        }
    }

    public void exportAlerts(String path) {

        try (BufferedWriter bw =
                     new BufferedWriter(
                             new FileWriter(path))) {

            for (Alert alert : alerts) {

                bw.write(alert.toString());

                bw.newLine();
            }

            System.out.println(
                    "Alertes exportées vers "
                            + path);

        } catch (IOException e) {

            System.out.println(
                    "Erreur export : "
                            + e.getMessage());
        }
    }
}