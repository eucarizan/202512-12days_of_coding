import java.io.*;
import java.util.*;

public class SecurityRules {
    public static void main(String[] args) throws IOException {
        if (args.length < 1) {
            System.err.println("Usage: java SecurityRules <inputfile>");
            System.exit(1);
        }

        BufferedReader reader = new BufferedReader(new FileReader(args[0]));
        List<String> passwords = new ArrayList<>();
        String line;
        while ((line = reader.readLine()) != null && !line.isEmpty()) {
            passwords.add(line);
        }
        reader.close();

        String bestPassword = "";
        double bestScore = -1;

        for (String password : passwords) {
            double score = calculateScore(password);
            if (score > bestScore) {
                bestScore = score;
                bestPassword = password;
            }
        }

        System.out.println(bestPassword);
    }

    private static double calculateScore(String password) {
        // Rule 1: Base score is length
        double score = password.length();

        // Rule 2: Check for required character categories
        boolean hasLower = password.matches(".*[a-z].*");
        boolean hasUpper = password.matches(".*[A-Z].*");
        boolean hasDigit = password.matches(".*[0-9].*");
        boolean hasSpecial = password.matches(".*[!@#$%^&*].*");

        if (!hasLower) score *= 0.75;
        if (!hasUpper) score *= 0.75;
        if (!hasDigit) score *= 0.75;
        if (!hasSpecial) score *= 0.75;

        // Rule 3: Check for repeated characters (>= 30%)
        Map<Character, Integer> charCount = new HashMap<>();
        for (char c : password.toCharArray()) {
            charCount.merge(c, 1, Integer::sum);
        }

        int maxCount = charCount.values().stream().max(Integer::compareTo).orElse(0);
        double threshold = password.length() * 0.30;

        if (maxCount >= threshold) {
            score -= maxCount;
        }

        return score;
    }
}
