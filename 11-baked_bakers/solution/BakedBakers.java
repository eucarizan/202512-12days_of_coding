import java.io.*;
import java.util.*;

public class BakedBakers {
    static int[] duration;
    static List<Integer>[] dependencies;
    static List<Integer>[] dependents;
    static int[] criticalPath;
    static int numTasks;

    public static void main(String[] args) throws IOException {
        if (args.length < 1) {
            System.err.println("Usage: java BakedBakers <inputfile>");
            System.exit(1);
        }

        BufferedReader reader = new BufferedReader(new FileReader(args[0]));
        List<String> lines = new ArrayList<>();
        String line;
        while ((line = reader.readLine()) != null && !line.isEmpty()) {
            lines.add(line);
        }
        reader.close();

        numTasks = lines.size();
        duration = new int[numTasks];
        dependencies = new ArrayList[numTasks];
        dependents = new ArrayList[numTasks];
        criticalPath = new int[numTasks];

        for (int i = 0; i < numTasks; i++) {
            dependencies[i] = new ArrayList<>();
            dependents[i] = new ArrayList<>();
        }

        // Parse input
        for (String l : lines) {
            String[] parts = l.split(",");
            int id = Integer.parseInt(parts[0].trim());
            int dur = Integer.parseInt(parts[1].trim());
            String deps = parts[2].trim();

            duration[id] = dur;

            if (!deps.equals("none")) {
                String[] depList = deps.split(":");
                for (String d : depList) {
                    int depId = Integer.parseInt(d.trim());
                    dependencies[id].add(depId);
                    dependents[depId].add(id);
                }
            }
        }

        // Calculate critical path (longest path from each task to end)
        // Using topological order (reverse)
        boolean[] visited = new boolean[numTasks];
        for (int i = 0; i < numTasks; i++) {
            if (!visited[i]) {
                calculateCriticalPath(i, visited);
            }
        }

        // HLFET scheduling with 11 workers
        int maxWorkers = 11;
        int[] finishTime = new int[numTasks];
        Arrays.fill(finishTime, -1);

        int[] remainingDeps = new int[numTasks];
        for (int i = 0; i < numTasks; i++) {
            remainingDeps[i] = dependencies[i].size();
        }

        // Priority queue for ready tasks (by critical path descending, then task ID ascending)
        PriorityQueue<Integer> readyTasks = new PriorityQueue<>((a, b) -> {
            if (criticalPath[b] != criticalPath[a]) {
                return criticalPath[b] - criticalPath[a];
            }
            return a - b;  // tie-breaker: lower task ID first
        });

        // Priority queue for worker finish events (time, taskId)
        PriorityQueue<int[]> workerEvents = new PriorityQueue<>(
            Comparator.comparingInt(a -> a[0])
        );

        // Initialize with tasks that have no dependencies
        for (int i = 0; i < numTasks; i++) {
            if (remainingDeps[i] == 0) {
                readyTasks.offer(i);
            }
        }

        int currentTime = 0;
        int busyWorkers = 0;
        int completedTasks = 0;

        while (completedTasks < numTasks) {
            // Assign ready tasks to available workers
            while (!readyTasks.isEmpty() && busyWorkers < maxWorkers) {
                int task = readyTasks.poll();
                int taskFinishTime = currentTime + duration[task];
                finishTime[task] = taskFinishTime;
                workerEvents.offer(new int[]{taskFinishTime, task});
                busyWorkers++;
            }

            // If no workers available or no ready tasks, advance time to next event
            if (workerEvents.isEmpty()) break;

            // Process next event(s) at the same time
            int nextEventTime = workerEvents.peek()[0];
            currentTime = nextEventTime;

            while (!workerEvents.isEmpty() && workerEvents.peek()[0] == currentTime) {
                int[] event = workerEvents.poll();
                int completedTask = event[1];
                busyWorkers--;
                completedTasks++;

                // Update dependents
                for (int dep : dependents[completedTask]) {
                    remainingDeps[dep]--;
                    if (remainingDeps[dep] == 0) {
                        readyTasks.offer(dep);
                    }
                }
            }
        }

        // Find max finish time
        int maxFinishTime = 0;
        for (int i = 0; i < numTasks; i++) {
            maxFinishTime = Math.max(maxFinishTime, finishTime[i]);
        }

        System.out.println(maxFinishTime);
    }

    static int calculateCriticalPath(int task, boolean[] visited) {
        if (visited[task]) return criticalPath[task];
        visited[task] = true;

        int maxDepPath = 0;
        for (int dep : dependents[task]) {
            maxDepPath = Math.max(maxDepPath, calculateCriticalPath(dep, visited));
        }

        criticalPath[task] = duration[task] + maxDepPath;
        return criticalPath[task];
    }
}
