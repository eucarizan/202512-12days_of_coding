import java.io.*;
import java.util.*;

public class LittleDrummers {
    public static void main(String[] args) throws IOException {
        if (args.length < 1) {
            System.err.println("Usage: java LittleDrummers <inputfile>");
            System.exit(1);
        }

        BufferedReader reader = new BufferedReader(new FileReader(args[0]));

        // Parse sequences into arrays of beats
        int[][] beats = new int[10][];

        for (int i = 0; i < 10; i++) {
            String line = reader.readLine().trim();
            String[] parts = line.split(",");
            beats[i] = new int[parts.length];
            for (int j = 0; j < parts.length; j++) {
                beats[i][j] = Integer.parseInt(parts[j].trim());
            }
        }
        reader.close();

        // Use first sequence as reference
        int[] ref = beats[0];
        int refLen = ref.length;

        // Try all substring lengths from longest to shortest
        for (int len = refLen; len >= 1; len--) {
            // Try all starting positions for this length
            for (int start = 0; start <= refLen - len; start++) {
                // Extract candidate subsequence
                int[] candidate = Arrays.copyOfRange(ref, start, start + len);

                // Check if this subsequence exists in all other sequences
                boolean foundInAll = true;
                for (int i = 1; i < 10; i++) {
                    if (!containsSubsequence(beats[i], candidate)) {
                        foundInAll = false;
                        break;
                    }
                }

                if (foundInAll) {
                    System.out.println(len);
                    return;
                }
            }
        }

        System.out.println(0);
    }

    private static boolean containsSubsequence(int[] sequence, int[] subseq) {
        int seqLen = sequence.length;
        int subLen = subseq.length;

        for (int i = 0; i <= seqLen - subLen; i++) {
            boolean match = true;
            for (int j = 0; j < subLen; j++) {
                if (sequence[i + j] != subseq[j]) {
                    match = false;
                    break;
                }
            }
            if (match) return true;
        }
        return false;
    }
}
