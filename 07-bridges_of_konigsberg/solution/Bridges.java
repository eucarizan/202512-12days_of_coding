import java.io.*;
import java.util.*;

public class Bridges {
    public static void main(String[] args) throws IOException {
        if (args.length < 1) {
            System.err.println("Usage: java Bridges <inputfile>");
            System.exit(1);
        }

        BufferedReader reader = new BufferedReader(new FileReader(args[0]));

        // Count degree of each landmass
        Map<String, Integer> degree = new HashMap<>();

        String line;
        while ((line = reader.readLine()) != null && !line.isEmpty()) {
            String[] parts = line.split(",");
            String a = parts[0].trim();
            String b = parts[1].trim();

            // Each bridge adds 1 to the degree of both landmasses
            degree.merge(a, 1, Integer::sum);
            degree.merge(b, 1, Integer::sum);
        }
        reader.close();

        // Count landmasses with odd degree
        int oddCount = 0;
        for (int d : degree.values()) {
            if (d % 2 != 0) {
                oddCount++;
            }
        }

        // Calculate result
        int result;
        if (oddCount == 0 || oddCount == 2) {
            result = 0;
        } else {
            result = (oddCount / 2) - 1;
        }

        System.out.println(result);
    }
}
