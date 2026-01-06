import java.io.*;
import java.util.*;

public class Handshakes {
    public static void main(String[] args) throws IOException {
        if (args.length < 1) {
            System.err.println("Usage: java Handshakes <inputfile>");
            System.exit(1);
        }

        BufferedReader reader = new BufferedReader(new FileReader(args[0]));

        String startNode = reader.readLine().trim();

        // Build adjacency list
        Map<String, List<String>> graph = new HashMap<>();

        String line;
        while ((line = reader.readLine()) != null && !line.isEmpty()) {
            String[] parts = line.split(",");
            String a = parts[0].trim();
            String b = parts[1].trim();

            graph.computeIfAbsent(a, k -> new ArrayList<>()).add(b);
            graph.computeIfAbsent(b, k -> new ArrayList<>()).add(a);
        }
        reader.close();

        // BFS to find furthest node
        Map<String, Integer> distance = new HashMap<>();
        Queue<String> queue = new LinkedList<>();

        queue.offer(startNode);
        distance.put(startNode, 0);

        while (!queue.isEmpty()) {
            String current = queue.poll();
            int currentDist = distance.get(current);

            List<String> neighbors = graph.getOrDefault(current, new ArrayList<>());
            for (String neighbor : neighbors) {
                if (!distance.containsKey(neighbor)) {
                    distance.put(neighbor, currentDist + 1);
                    queue.offer(neighbor);
                }
            }
        }

        // Find max distance and the alphabetically first node at that distance
        int maxDist = 0;
        String furthestNode = startNode;

        for (Map.Entry<String, Integer> entry : distance.entrySet()) {
            String node = entry.getKey();
            int dist = entry.getValue();

            if (dist > maxDist || (dist == maxDist && node.compareTo(furthestNode) < 0)) {
                maxDist = dist;
                furthestNode = node;
            }
        }

        System.out.println(furthestNode);
    }
}
