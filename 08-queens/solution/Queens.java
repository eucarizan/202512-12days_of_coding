import java.io.*;

public class Queens {
    public static void main(String[] args) throws IOException {
        if (args.length < 1) {
            System.err.println("Usage: java Queens <inputfile>");
            System.exit(1);
        }

        BufferedReader reader = new BufferedReader(new FileReader(args[0]));

        int[][] queens = new int[8][2];

        for (int i = 0; i < 8; i++) {
            String line = reader.readLine();
            String[] parts = line.split(",");
            queens[i][0] = Integer.parseInt(parts[0].trim());  // row
            queens[i][1] = Integer.parseInt(parts[1].trim());  // col
        }
        reader.close();

        // Count attacking pairs
        int conflicts = 0;

        for (int i = 0; i < 8; i++) {
            for (int j = i + 1; j < 8; j++) {
                int row1 = queens[i][0];
                int col1 = queens[i][1];
                int row2 = queens[j][0];
                int col2 = queens[j][1];

                // Same row
                if (row1 == row2) {
                    conflicts++;
                    continue;
                }

                // Same column
                if (col1 == col2) {
                    conflicts++;
                    continue;
                }

                // Same diagonal (both directions)
                if (Math.abs(row1 - row2) == Math.abs(col1 - col2)) {
                    conflicts++;
                }
            }
        }

        System.out.println(conflicts);
    }
}
