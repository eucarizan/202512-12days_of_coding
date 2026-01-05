import java.io.*;
import java.util.*;

public class NastyBug {
    public static void main(String[] args) throws IOException {
        if (args.length < 1) {
            System.err.println("Usage: java NastyBug <logfile>");
            System.exit(1);
        }

        String filePath = args[0];
        BufferedReader reader = new BufferedReader(new FileReader(filePath));

        Map<String, Integer> overallCount = new HashMap<>();
        Map<String, Integer> incidentCount = new HashMap<>();

        String line;
        while ((line = reader.readLine()) != null && !line.isEmpty()) {
            String[] parts = line.split(" ");
            if (parts.length < 2) continue;

            String time = parts[0];
            String error = parts[1];

            // Count overall errors
            overallCount.merge(error, 1, Integer::sum);

            // Check if in incident timeframe (15:00 to 15:30 inclusive)
            if (isInIncidentWindow(time)) {
                incidentCount.merge(error, 1, Integer::sum);
            }
        }
        reader.close();

        // Find the most common error overall (background noise)
        String backgroundNoise = overallCount.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("");

        // Find the most common error during incident, excluding background noise
        String incidentError = incidentCount.entrySet().stream()
                .filter(e -> !e.getKey().equals(backgroundNoise))
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("");

        System.out.println(incidentError);
    }

    private static boolean isInIncidentWindow(String time) {
        String[] parts = time.split(":");
        int hour = Integer.parseInt(parts[0]);
        int minute = Integer.parseInt(parts[1]);

        int totalMinutes = hour * 60 + minute;
        int startMinutes = 15 * 60;      // 15:00
        int endMinutes = 15 * 60 + 30;   // 15:30

        return totalMinutes >= startMinutes && totalMinutes <= endMinutes;
    }
}
