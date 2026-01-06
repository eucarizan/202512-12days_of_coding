import java.io.*;
import java.util.*;

public class CatLives {
    public static void main(String[] args) throws IOException {
        if (args.length < 1) {
            System.err.println("Usage: java CatLives <inputfile>");
            System.exit(1);
        }

        BufferedReader reader = new BufferedReader(new FileReader(args[0]));

        int[][] grid = new int[20][20];

        for (int i = 0; i < 20; i++) {
            String line = reader.readLine();
            String[] parts = line.split(",");
            for (int j = 0; j < 20; j++) {
                grid[i][j] = Integer.parseInt(parts[j].trim());
            }
        }
        reader.close();

        // Dijkstra's algorithm
        int[][] dist = new int[20][20];
        for (int[] row : dist) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        // Priority queue: {cost, row, col}
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));

        // Start at (0,0) with cost = grid[0][0]
        dist[0][0] = grid[0][0];
        pq.offer(new int[]{grid[0][0], 0, 0});

        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int cost = curr[0];
            int row = curr[1];
            int col = curr[2];

            // Skip if we've found a better path already
            if (cost > dist[row][col]) {
                continue;
            }

            // Check all 4 neighbors
            for (int i = 0; i < 4; i++) {
                int newRow = row + dr[i];
                int newCol = col + dc[i];

                if (newRow >= 0 && newRow < 20 && newCol >= 0 && newCol < 20) {
                    int newCost = cost + grid[newRow][newCol];

                    if (newCost < dist[newRow][newCol]) {
                        dist[newRow][newCol] = newCost;
                        pq.offer(new int[]{newCost, newRow, newCol});
                    }
                }
            }
        }

        System.out.println(dist[19][19]);
    }
}
