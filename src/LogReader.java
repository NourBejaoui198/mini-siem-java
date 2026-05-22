import java.io.*;
import java.util.*;

public class LogReader {

    public static List<String> readLogs(String path) {

        List<String> logs = new ArrayList<>();

        try (BufferedReader br =
                     new BufferedReader(
                             new FileReader(path))) {

            String line;

            while ((line = br.readLine()) != null) {

                if (!line.trim().isEmpty()) {
                    logs.add(line);
                }
            }

        } catch (IOException e) {

            System.out.println(
                    "Erreur lecture fichier : "
                            + e.getMessage());
        }

        return logs;
    }
}