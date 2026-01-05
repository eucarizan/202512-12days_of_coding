import java.io.*;

public class DiningElves {
    public static void main(String[] args) throws IOException {
        if (args.length < 1) {
            System.err.println("Usage: java DiningElves <inputfile>");
            System.exit(1);
        }

        BufferedReader reader = new BufferedReader(new FileReader(args[0]));

        // Track if each fork is held (forks 1-4, using index 0-3)
        boolean[] forkHeld = new boolean[5];  // index 1-4 used
        int contentions = 0;

        String line;
        while ((line = reader.readLine()) != null && !line.isEmpty()) {
            String[] parts = line.split(",");
            // parts[0] = elf name (ignored per hint)
            String action = parts[1];
            int forkId = Integer.parseInt(parts[2]);

            if (action.equals("pick")) {
                if (forkHeld[forkId]) {
                    // Fork already held - contention!
                    contentions++;
                } else {
                    // Fork is free, pick it up
                    forkHeld[forkId] = true;
                }
            } else if (action.equals("release")) {
                forkHeld[forkId] = false;
            }
        }
        reader.close();

        System.out.println(contentions);
    }
}
