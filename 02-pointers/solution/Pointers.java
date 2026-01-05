import java.io.*;
import java.util.*;

public class Pointers {
    public static void main(String[] args) throws IOException {
        if (args.length < 1) {
            System.err.println("Usage: java Pointers <inputfile>");
            System.exit(1);
        }

        BufferedReader reader = new BufferedReader(new FileReader(args[0]));
        int target = Integer.parseInt(reader.readLine().trim());
        String[] parts = reader.readLine().trim().split(",");
        reader.close();

        int[] sweetness = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            sweetness[i] = Integer.parseInt(parts[i].trim());
        }

        // Two pointers approach
        int left = 0;
        int right = sweetness.length - 1;
        int bestSum = sweetness[left] + sweetness[right];

        while (left < right) {
            int sum = sweetness[left] + sweetness[right];

            // Check if this sum is closer to 2*target
            if (Math.abs(sum - 2 * target) < Math.abs(bestSum - 2 * target)) {
                bestSum = sum;
            }

            if (sum < 2 * target) {
                left++;
            } else if (sum > 2 * target) {
                right--;
            } else {
                // Exact match
                break;
            }
        }

        // Calculate average, round up if decimal
        int result = (bestSum + 1) / 2;  // This rounds up for odd sums
        System.out.println(result);
    }
}
