import java.io.*;
import java.util.*;

public class PointedStar {
    public static void main(String[] args) throws IOException {
        if (args.length < 1) {
            System.err.println("Usage: java PointedStar <inputfile>");
            System.exit(1);
        }

        BufferedReader reader = new BufferedReader(new FileReader(args[0]));

        double[] x = new double[10];
        double[] y = new double[10];

        for (int i = 0; i < 10; i++) {
            String line = reader.readLine();
            String[] parts = line.split(",");
            x[i] = Double.parseDouble(parts[0]);
            y[i] = Double.parseDouble(parts[1]);
        }
        reader.close();

        // Shoelace formula
        double sum1 = 0;
        double sum2 = 0;
        int n = 10;

        for (int i = 0; i < n; i++) {
            sum1 += x[i] * y[(i + 1) % n];
            sum2 += y[i] * x[(i + 1) % n];
        }

        double area = Math.abs(sum1 - sum2) / 2.0;

        // Output with dot as decimal separator, rounded to 2 decimal places
        System.out.printf(Locale.ENGLISH, "%.2f%n", area);
    }
}
