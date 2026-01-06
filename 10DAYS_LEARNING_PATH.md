# 10+ Days Programming Challenge: Complete Learning Path

A comprehensive step-by-step guide to mastering the prerequisite concepts needed for each day's challenge, organized from foundational to advanced topics.

---

## Table of Contents

- [Overview](#overview)
- [Skill Progression Map](#skill-progression-map)
- [Foundation Skills (Required for All Days)](#foundation-skills-required-for-all-days)
  - [Java Basics](#java-basics)
  - [File I/O](#file-io)
  - [Collections Framework](#collections-framework)
- [Day 1: Nasty Bug - Log Analysis](#day-1-nasty-bug---log-analysis)
- [Day 2: Pointers - Two Pointers Technique](#day-2-pointers---two-pointers-technique)
- [Day 3: Security Rules - Password Validation](#day-3-security-rules---password-validation)
- [Day 4: Dining Elves - Resource Contention](#day-4-dining-elves---resource-contention)
- [Day 5: Pointed Star - Coordinate Geometry](#day-5-pointed-star---coordinate-geometry)
- [Day 6: Handshakes - BFS Graph Traversal](#day-6-handshakes---bfs-graph-traversal)
- [Day 7: Bridges of Konigsberg - Eulerian Paths](#day-7-bridges-of-konigsberg---eulerian-paths)
- [Day 8: Queens - N-Queens Validation](#day-8-queens---n-queens-validation)
- [Day 9: Cat Lives - Dijkstra's Shortest Path](#day-9-cat-lives---dijkstras-shortest-path)
- [Day 10: Little Drummers - Longest Common Substring](#day-10-little-drummers---longest-common-substring)
- [Day 11: Baked Bakers - Task Scheduling (Critical Path)](#day-11-baked-bakers---task-scheduling-critical-path)
- [Learning Sequence Recommendations](#learning-sequence-recommendations)
- [Common Patterns Across Days](#common-patterns-across-days)
- [Resources](#resources)

---

## Overview

This challenge series progressively builds your problem-solving skills across multiple domains:

| Day | Problem | Core Concepts | Difficulty |
|-----|---------|---------------|------------|
| 1 | Nasty Bug | HashMap, Time Parsing, Filtering | Beginner |
| 2 | Pointers | Two Pointers, Sorted Arrays | Beginner-Intermediate |
| 3 | Security Rules | Regex, Scoring Functions | Beginner-Intermediate |
| 4 | Dining Elves | State Simulation, Resource Contention | Intermediate |
| 5 | Pointed Star | Coordinate Geometry, Shoelace Formula | Intermediate |
| 6 | Handshakes | BFS, Graph Traversal | Intermediate |
| 7 | Bridges | Eulerian Paths, Graph Theory | Intermediate-Advanced |
| 8 | Queens | 2D Coordinates, Diagonal Math | Intermediate |
| 9 | Cat Lives | Dijkstra's Algorithm, Priority Queue | Advanced |
| 10 | Drummers | String Algorithms, Substring Matching | Intermediate-Advanced |
| 11 | Bakers | Task Scheduling, Critical Path, DAGs | Advanced |

---

## Skill Progression Map

```
                    Foundation Layer
    ┌─────────────────────────────────────────────────┐
    │  Java Basics → File I/O → Collections (HashMap) │
    └─────────────────────────────────────────────────┘
                          │
         ┌────────────────┼────────────────┐
         ▼                ▼                ▼
    ┌─────────┐     ┌──────────┐     ┌──────────┐
    │  Day 1  │     │  Day 3   │     │  Day 4   │
    │ HashMap │     │  Regex   │     │  State   │
    │ Streams │     │ Scoring  │     │  Arrays  │
    └────┬────┘     └────┬─────┘     └────┬─────┘
         │               │                │
         ▼               ▼                ▼
    ┌─────────┐     ┌──────────┐     ┌──────────┐
    │  Day 2  │     │  Day 5   │     │  Day 8   │
    │Two Ptrs │     │ Geometry │     │ 2D Coords│
    │ Sorted  │     │ Shoelace │     │ Diagonal │
    └────┬────┘     └────┬─────┘     └────┬─────┘
         │               │                │
         └───────┬───────┴────────┬───────┘
                 ▼                ▼
           ┌──────────┐     ┌──────────┐
           │  Day 6   │     │  Day 10  │
           │   BFS    │     │ Strings  │
           │  Graphs  │     │ Substrng │
           └────┬─────┘     └────┬─────┘
                │                │
         ┌──────┴──────┐         │
         ▼             ▼         │
    ┌─────────┐   ┌─────────┐    │
    │  Day 7  │   │  Day 9  │    │
    │ Eulerian│   │Dijkstra │    │
    │  Paths  │   │ Shortest│    │
    └────┬────┘   └────┬────┘    │
         │             │         │
         └──────┬──────┴─────────┘
                ▼
          ┌──────────┐
          │  Day 11  │
          │ Critical │
          │   Path   │
          └──────────┘
```

---

## Foundation Skills (Required for All Days)

### Java Basics

**Prerequisites:**
- Variables and data types (int, double, String, boolean)
- Control flow (if/else, loops)
- Arrays and basic operations
- Methods and return values
- Command line arguments

```java
// Command line arguments pattern (used in all solutions)
public static void main(String[] args) throws IOException {
    if (args.length < 1) {
        System.err.println("Usage: java Program <inputfile>");
        System.exit(1);
    }
    String filePath = args[0];
}
```

### File I/O

**Core Pattern (used in ALL days):**

```java
import java.io.*;

// Reading file line by line
BufferedReader reader = new BufferedReader(new FileReader(filePath));
String line;
while ((line = reader.readLine()) != null && !line.isEmpty()) {
    // Process line
    String[] parts = line.split(",");
}
reader.close();
```

**Key Methods:**
- `BufferedReader` + `FileReader` - file reading
- `readLine()` - read one line
- `trim()` - remove whitespace
- `split(",")` - parse CSV
- `Integer.parseInt()` - string to int
- `Double.parseDouble()` - string to double

### Collections Framework

**HashMap (Days 1, 3, 6, 7):**
```java
import java.util.*;

Map<String, Integer> count = new HashMap<>();

// Counting pattern
count.merge(key, 1, Integer::sum);
// OR
count.put(key, count.getOrDefault(key, 0) + 1);

// Iteration
for (Map.Entry<String, Integer> entry : count.entrySet()) {
    String key = entry.getKey();
    Integer value = entry.getValue();
}
```

**ArrayList (Days 3, 6, 11):**
```java
List<String> items = new ArrayList<>();
items.add("element");
items.get(0);
items.size();
```

**Queue (Days 6, 9, 11):**
```java
Queue<String> queue = new LinkedList<>();
queue.offer("element");  // add
String item = queue.poll();  // remove
queue.isEmpty();
```

**PriorityQueue (Days 9, 11):**
```java
PriorityQueue<Integer> pq = new PriorityQueue<>();  // min-heap
pq.offer(5);
int min = pq.poll();
```

---

## Day 1: Nasty Bug - Log Analysis

### Problem Summary
Analyze server logs to find the error that spiked during an incident window, excluding the most common "background noise" error.

### Prerequisites Checklist
- [ ] File I/O with BufferedReader
- [ ] HashMap for counting occurrences
- [ ] Time parsing (HH:MM format)
- [ ] Stream API basics (optional but elegant)
- [ ] Filtering data by criteria

### Key Concepts

#### 1. Time Parsing and Comparison
```java
private static boolean isInIncidentWindow(String time) {
    String[] parts = time.split(":");
    int hour = Integer.parseInt(parts[0]);
    int minute = Integer.parseInt(parts[1]);

    int totalMinutes = hour * 60 + minute;
    int startMinutes = 15 * 60;      // 15:00
    int endMinutes = 15 * 60 + 30;   // 15:30

    return totalMinutes >= startMinutes && totalMinutes <= endMinutes;
}
```

#### 2. Counting with HashMap
```java
Map<String, Integer> overallCount = new HashMap<>();
Map<String, Integer> incidentCount = new HashMap<>();

// Count pattern
overallCount.merge(error, 1, Integer::sum);
```

#### 3. Finding Maximum with Filtering (Stream API)
```java
String incidentError = incidentCount.entrySet().stream()
    .filter(e -> !e.getKey().equals(backgroundNoise))
    .max(Map.Entry.comparingByValue())
    .map(Map.Entry::getKey)
    .orElse("");
```

### Learning Path
1. **Basic**: Read file, print each line
2. **Intermediate**: Count errors using HashMap
3. **Advanced**: Filter by time window, exclude background noise

---

## Day 2: Pointers - Two Pointers Technique

### Problem Summary
Given a sorted array of sweetness values and a target, find two chocolates whose average sweetness is closest to the target.

### Prerequisites Checklist
- [ ] Array manipulation
- [ ] Sorted array properties
- [ ] Two pointers algorithm
- [ ] Mathematical optimization (minimizing difference)
- [ ] Rounding arithmetic

### Key Concepts

#### 1. Two Pointers Pattern
```java
int left = 0;
int right = array.length - 1;

while (left < right) {
    int sum = array[left] + array[right];

    if (sum < target) {
        left++;      // Need larger sum
    } else if (sum > target) {
        right--;     // Need smaller sum
    } else {
        break;       // Exact match
    }
}
```

#### 2. Finding Closest Value
```java
int bestSum = array[left] + array[right];

while (left < right) {
    int sum = array[left] + array[right];

    // Update if closer to 2*target
    if (Math.abs(sum - 2 * target) < Math.abs(bestSum - 2 * target)) {
        bestSum = sum;
    }
    // ... move pointers
}
```

#### 3. Rounding Up
```java
// Integer division that rounds up for odd numbers
int result = (bestSum + 1) / 2;
```

### Learning Path
1. **Basic**: Understand two pointers on sorted array
2. **Intermediate**: Find exact sum target
3. **Advanced**: Find closest sum, handle rounding

### Why Two Pointers Works
- Array is **sorted** (ascending)
- Moving left pointer increases sum
- Moving right pointer decreases sum
- O(n) time complexity vs O(n²) brute force

---

## Day 3: Security Rules - Password Validation

### Problem Summary
Score passwords based on multiple rules (length, character types, repetition) and find the strongest password.

### Prerequisites Checklist
- [ ] Regular expressions (regex)
- [ ] Character classification
- [ ] HashMap for frequency counting
- [ ] Scoring/rating functions
- [ ] Stream operations (max)

### Key Concepts

#### 1. Regular Expressions for Character Classes
```java
boolean hasLower = password.matches(".*[a-z].*");
boolean hasUpper = password.matches(".*[A-Z].*");
boolean hasDigit = password.matches(".*[0-9].*");
boolean hasSpecial = password.matches(".*[!@#$%^&*].*");
```

**Regex breakdown:**
- `.*` - any characters (zero or more)
- `[a-z]` - character class: lowercase letters
- `[0-9]` - character class: digits
- `[!@#$%^&*]` - character class: specific special chars

#### 2. Character Frequency Analysis
```java
Map<Character, Integer> charCount = new HashMap<>();
for (char c : password.toCharArray()) {
    charCount.merge(c, 1, Integer::sum);
}

int maxCount = charCount.values().stream()
    .max(Integer::compareTo)
    .orElse(0);
```

#### 3. Multi-Rule Scoring
```java
private static double calculateScore(String password) {
    double score = password.length();  // Base score

    // Penalize missing character types
    if (!hasLower) score *= 0.75;
    if (!hasUpper) score *= 0.75;
    // ...

    // Penalize repetition
    if (maxCount >= threshold) {
        score -= maxCount;
    }

    return score;
}
```

### Learning Path
1. **Basic**: Check password length
2. **Intermediate**: Use regex for character classes
3. **Advanced**: Implement multi-rule scoring system

---

## Day 4: Dining Elves - Resource Contention

### Problem Summary
Simulate the Dining Philosophers problem: track fork pick/release actions and count contentions (when an elf tries to pick up a fork already held).

### Prerequisites Checklist
- [ ] Boolean arrays for state tracking
- [ ] Event simulation
- [ ] String parsing
- [ ] Understanding of resource contention/deadlock concepts

### Key Concepts

#### 1. State Tracking with Boolean Array
```java
boolean[] forkHeld = new boolean[5];  // Tracks if each fork is held
int contentions = 0;
```

#### 2. Event Processing
```java
String[] parts = line.split(",");
String action = parts[1];
int forkId = Integer.parseInt(parts[2]);

if (action.equals("pick")) {
    if (forkHeld[forkId]) {
        contentions++;  // Fork already held - contention!
    } else {
        forkHeld[forkId] = true;
    }
} else if (action.equals("release")) {
    forkHeld[forkId] = false;
}
```

### The Dining Philosophers Problem
Classic concurrency problem:
- N philosophers sit at a round table
- N forks between them
- Each needs 2 forks to eat
- **Contention**: Two philosophers reach for same fork
- **Deadlock**: All hold one fork, wait for another

### Learning Path
1. **Basic**: Understand state machines
2. **Intermediate**: Track resource state with arrays
3. **Advanced**: Understand concurrency patterns (deadlock, contention)

---

## Day 5: Pointed Star - Coordinate Geometry

### Problem Summary
Calculate the area of a polygon (star) given its 10 vertices using the Shoelace formula.

### Prerequisites Checklist
- [ ] 2D coordinate systems
- [ ] Polygon concepts
- [ ] Shoelace formula
- [ ] Modular arithmetic for circular arrays
- [ ] Floating-point formatting

### Key Concepts

#### 1. Shoelace Formula
Area of a polygon with vertices (x₁,y₁), (x₂,y₂), ..., (xₙ,yₙ):

```
Area = |Σᵢ(xᵢ × yᵢ₊₁) - Σᵢ(yᵢ × xᵢ₊₁)| / 2
```

**Implementation:**
```java
double sum1 = 0, sum2 = 0;
int n = 10;

for (int i = 0; i < n; i++) {
    sum1 += x[i] * y[(i + 1) % n];  // x[i] * y[next]
    sum2 += y[i] * x[(i + 1) % n];  // y[i] * x[next]
}

double area = Math.abs(sum1 - sum2) / 2.0;
```

#### 2. Circular Array Access
```java
// (i + 1) % n wraps around: 0→1→2→...→9→0
y[(i + 1) % n]  // Next element, wrapping at end
```

#### 3. Formatted Output
```java
System.out.printf(Locale.ENGLISH, "%.2f%n", area);
// Locale.ENGLISH ensures dot as decimal separator
```

### Why Shoelace Works
- Cross-product of vectors from origin
- Sums signed areas of triangles
- Works for any simple polygon (convex or concave)

### Learning Path
1. **Basic**: Understand coordinates and polygon vertices
2. **Intermediate**: Implement Shoelace formula
3. **Advanced**: Handle circular indexing, floating-point formatting

---

## Day 6: Handshakes - BFS Graph Traversal

### Problem Summary
Find the person furthest (by handshake distance) from a starting person in a social network graph.

### Prerequisites Checklist
- [ ] Graph representation (adjacency list)
- [ ] Queue data structure
- [ ] Breadth-First Search (BFS) algorithm
- [ ] Distance tracking
- [ ] Tie-breaking (alphabetical order)

### Key Concepts

#### 1. Building an Adjacency List
```java
Map<String, List<String>> graph = new HashMap<>();

// For each edge a-b (undirected)
graph.computeIfAbsent(a, k -> new ArrayList<>()).add(b);
graph.computeIfAbsent(b, k -> new ArrayList<>()).add(a);
```

#### 2. BFS for Shortest Path
```java
Map<String, Integer> distance = new HashMap<>();
Queue<String> queue = new LinkedList<>();

queue.offer(startNode);
distance.put(startNode, 0);

while (!queue.isEmpty()) {
    String current = queue.poll();
    int currentDist = distance.get(current);

    for (String neighbor : graph.getOrDefault(current, new ArrayList<>())) {
        if (!distance.containsKey(neighbor)) {
            distance.put(neighbor, currentDist + 1);
            queue.offer(neighbor);
        }
    }
}
```

#### 3. Finding Maximum with Tie-Breaking
```java
for (Map.Entry<String, Integer> entry : distance.entrySet()) {
    String node = entry.getKey();
    int dist = entry.getValue();

    if (dist > maxDist || (dist == maxDist && node.compareTo(furthestNode) < 0)) {
        maxDist = dist;
        furthestNode = node;
    }
}
```

### BFS Properties
- Explores level by level
- **Finds shortest path** in unweighted graphs
- Time: O(V + E) where V=vertices, E=edges
- Uses Queue (FIFO)

### Learning Path
1. **Basic**: Represent graph as adjacency list
2. **Intermediate**: Implement BFS traversal
3. **Advanced**: Track distances, handle tie-breaking

---

## Day 7: Bridges of Konigsberg - Eulerian Paths

### Problem Summary
Determine if you can cross each bridge exactly once (Eulerian path), and if not, calculate minimum extra crossings needed.

### Prerequisites Checklist
- [ ] Graph theory basics (vertices, edges, degree)
- [ ] Eulerian path conditions
- [ ] Euler's theorem
- [ ] Multigraphs (multiple edges between vertices)
- [ ] Chinese Postman problem concept

### Key Concepts

#### 1. Vertex Degree Counting
```java
Map<String, Integer> degree = new HashMap<>();

// Each edge adds 1 to degree of BOTH endpoints
degree.put(a, degree.getOrDefault(a, 0) + 1);
degree.put(b, degree.getOrDefault(b, 0) + 1);
```

#### 2. Euler's Theorem

| Odd-degree vertices | Eulerian Path? | Eulerian Circuit? |
|---------------------|----------------|-------------------|
| 0 | Yes | Yes |
| 2 | Yes | No |
| 4+ | No | No |

#### 3. Minimum Extra Crossings Formula
```java
int oddCount = 0;
for (int deg : degree.values()) {
    if (deg % 2 == 1) oddCount++;
}

// Eulerian path exists
if (oddCount == 0 || oddCount == 2) {
    return 0;
}

// Need extra crossings
return (oddCount / 2) - 1;
```

**Why (oddCount / 2) - 1:**
- Need exactly 2 odd vertices for Eulerian path
- Each pairing reduces odd vertices by 2
- Formula: (oddCount - 2) / 2 = oddCount/2 - 1

### Multigraph Warning
```java
// WRONG: Using Set (loses duplicate edges)
Set<String> neighbors = new HashSet<>();

// CORRECT: Count each edge
degree.put(a, degree.getOrDefault(a, 0) + 1);
```

### Learning Path
1. **Basic**: Understand graphs and vertex degree
2. **Intermediate**: Learn Euler's theorem conditions
3. **Advanced**: Apply Chinese Postman formula

*See [Day 7 LEARNING_PATH.md](07-bridges_of_konigsberg/LEARNING_PATH.md) for detailed guide.*

---

## Day 8: Queens - N-Queens Validation

### Problem Summary
Given 8 queen positions on a chessboard, count how many pairs of queens are attacking each other.

### Prerequisites Checklist
- [ ] 2D coordinate systems
- [ ] Pairwise comparison pattern
- [ ] Diagonal detection mathematics
- [ ] Chess queen movement rules

### Key Concepts

#### 1. Queen Attack Detection
Queens attack on:
- Same **row**: `q1.row == q2.row`
- Same **column**: `q1.col == q2.col`
- Same **diagonal**

#### 2. Diagonal Mathematics (THE KEY INSIGHT)
```java
// Main diagonal (↘): row - col is constant
// Anti-diagonal (↙): row + col is constant

boolean onMainDiagonal = (q1.row - q1.col == q2.row - q2.col);
boolean onAntiDiagonal = (q1.row + q1.col == q2.row + q2.col);
```

**Visual:**
```
Main diagonal (row-col = 0):     Anti-diagonal (row+col = 4):
    0 1 2 3 4                        0 1 2 3 4
0   X . . . .                    0   . . . . X
1   . X . . .                    1   . . . X .
2   . . X . .                    2   . . X . .
3   . . . X .                    3   . X . . .
4   . . . . X                    4   X . . . .
```

#### 3. Checking All Pairs
```java
int conflicts = 0;
for (int i = 0; i < queens.size(); i++) {
    for (int j = i + 1; j < queens.size(); j++) {  // j = i+1 avoids duplicates
        if (isAttacking(queens.get(i), queens.get(j))) {
            conflicts++;
        }
    }
}
```

**Number of pairs:** C(8,2) = 28 pairs for 8 queens

### Learning Path
1. **Basic**: Understand queen movement rules
2. **Intermediate**: Check same row/column
3. **Advanced**: Diagonal detection with row±col formulas

*See [Day 8 LEARNING_PATH.md](08-queens/LEARNING_PATH.md) for detailed guide.*

---

## Day 9: Cat Lives - Dijkstra's Shortest Path

### Problem Summary
Find the minimum cost path through a 20x20 grid from top-left to bottom-right, where each cell has a hazard cost (0-3).

### Prerequisites Checklist
- [ ] 2D arrays (grids)
- [ ] Graph representation of grids
- [ ] Priority Queue with custom comparator
- [ ] Dijkstra's algorithm
- [ ] Why BFS doesn't work for weighted graphs

### Key Concepts

#### 1. Grid as Graph
```
Each cell = node
Adjacent cells (up/down/left/right) = edges
Hazard level = edge weight

int[][] directions = {{-1,0}, {1,0}, {0,-1}, {0,1}};
```

#### 2. Priority Queue with Custom Object
```java
class Cell implements Comparable<Cell> {
    int row, col, cost;

    public int compareTo(Cell other) {
        return Integer.compare(this.cost, other.cost);  // Min-heap by cost
    }
}

PriorityQueue<Cell> pq = new PriorityQueue<>();
```

#### 3. Dijkstra's Algorithm
```java
int[][] minCost = new int[rows][cols];
Arrays.fill(minCost[i], Integer.MAX_VALUE);

minCost[0][0] = grid[0][0];
pq.offer(new Cell(0, 0, grid[0][0]));

while (!pq.isEmpty()) {
    Cell current = pq.poll();

    // Skip if we've found a better path
    if (current.cost > minCost[current.row][current.col]) continue;

    // Early exit if reached destination
    if (current.row == rows-1 && current.col == cols-1) {
        return current.cost;
    }

    // Explore neighbors
    for (int[] dir : directions) {
        int newRow = current.row + dir[0];
        int newCol = current.col + dir[1];

        if (isValid(newRow, newCol)) {
            int newCost = current.cost + grid[newRow][newCol];
            if (newCost < minCost[newRow][newCol]) {
                minCost[newRow][newCol] = newCost;
                pq.offer(new Cell(newRow, newCol, newCost));
            }
        }
    }
}
```

### Why Dijkstra vs BFS
- **BFS**: Finds shortest path by **number of steps** (unweighted)
- **Dijkstra**: Finds shortest path by **total cost** (weighted)

### Learning Path
1. **Basic**: Understand grids as graphs
2. **Intermediate**: Implement BFS on grid (unweighted)
3. **Advanced**: Implement Dijkstra with PriorityQueue

*See [Day 9 LEARNING_PATH.md](09-cat_lives/LEARNING_PATH.md) for detailed guide.*

---

## Day 10: Little Drummers - Longest Common Substring

### Problem Summary
Find the longest contiguous sequence (substring) that appears in all 10 drummer rhythm patterns.

### Prerequisites Checklist
- [ ] String manipulation (substring, contains)
- [ ] Generating all substrings
- [ ] Checking substring across multiple strings
- [ ] Optimization strategies (start from longest)

### Key Concepts

#### 1. Substring vs Subsequence
```
String: "ABCDE"

Substrings (contiguous): "ABC", "BCD", "CDE", "AB", ...
Subsequences (can skip): "ACE", "ADE", "BD", ...

This problem requires SUBSTRING!
```

#### 2. Generating All Substrings
```java
String s = "ABCD";
for (int start = 0; start < s.length(); start++) {
    for (int end = start + 1; end <= s.length(); end++) {
        String sub = s.substring(start, end);
        // Check if sub appears in all other strings
    }
}
```

#### 3. Checking Across All Strings
```java
boolean inAll = true;
for (int i = 1; i < sequences.size(); i++) {
    if (!sequences.get(i).contains(substring)) {
        inAll = false;
        break;  // Early termination
    }
}
```

#### 4. Optimization: Start from Longest
```java
// Instead of checking all and tracking max,
// start from longest possible and stop at first match
for (int length = reference.length(); length > 0; length--) {
    for (int start = 0; start <= reference.length() - length; start++) {
        String sub = reference.substring(start, start + length);
        if (isInAllSequences(sub)) {
            return sub;  // First found is longest!
        }
    }
}
```

### Time Complexity
- Brute force: O(n² × m × k) where n=string length, m=count, k=avg length
- For 100-char strings × 10 sequences: Fast enough!

### Learning Path
1. **Basic**: Generate all substrings
2. **Intermediate**: Check substring in multiple strings
3. **Advanced**: Optimize with early termination

*See [Day 10 LEARNING_PATH.md](10-little_drummers/LEARNING_PATH.md) for detailed guide.*

---

## Day 11: Baked Bakers - Task Scheduling (Critical Path)

### Problem Summary
Schedule tasks with dependencies using 11 workers, finding the minimum completion time. Uses HLFET (Highest Level First with Estimated Time) scheduling with critical path analysis.

### Prerequisites Checklist
- [ ] Directed Acyclic Graphs (DAGs)
- [ ] Dependency management
- [ ] Topological sort concepts
- [ ] Critical Path Method (CPM)
- [ ] Priority Queue scheduling
- [ ] Recursion with memoization

### Key Concepts

#### 1. Dependency Graph
```java
List<Integer>[] dependencies = new ArrayList[numTasks];  // What this task needs
List<Integer>[] dependents = new ArrayList[numTasks];    // What needs this task

// Task 3 depends on tasks 1 and 2
dependencies[3].add(1);
dependencies[3].add(2);
dependents[1].add(3);
dependents[2].add(3);
```

#### 2. Critical Path Calculation
The critical path is the longest path through the DAG - determines minimum completion time.

```java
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
```

#### 3. HLFET Scheduling
Schedule tasks with highest critical path value first:

```java
// Priority: highest critical path first, then lowest task ID
PriorityQueue<Integer> readyTasks = new PriorityQueue<>((a, b) -> {
    if (criticalPath[b] != criticalPath[a]) {
        return criticalPath[b] - criticalPath[a];
    }
    return a - b;
});
```

#### 4. Event-Driven Simulation
```java
while (completedTasks < numTasks) {
    // Assign ready tasks to available workers
    while (!readyTasks.isEmpty() && busyWorkers < maxWorkers) {
        int task = readyTasks.poll();
        workerEvents.offer(new int[]{currentTime + duration[task], task});
        busyWorkers++;
    }

    // Advance to next completion event
    int nextEventTime = workerEvents.peek()[0];
    currentTime = nextEventTime;

    // Process completed tasks, update dependencies
    while (!workerEvents.isEmpty() && workerEvents.peek()[0] == currentTime) {
        int completedTask = workerEvents.poll()[1];
        for (int dep : dependents[completedTask]) {
            remainingDeps[dep]--;
            if (remainingDeps[dep] == 0) {
                readyTasks.offer(dep);
            }
        }
    }
}
```

### Key Scheduling Concepts
- **Ready task**: All dependencies completed
- **Critical path**: Longest path to completion
- **HLFET**: Prioritize tasks on critical path
- **Event-driven**: Jump to next completion time

### Learning Path
1. **Basic**: Understand DAGs and dependencies
2. **Intermediate**: Calculate critical paths recursively
3. **Advanced**: Implement priority-based scheduling with event simulation

---

## Learning Sequence Recommendations

### Recommended Order (Building Skills Progressively)

```
Week 1: Foundation
├── Day 1: Nasty Bug (HashMap, File I/O, Filtering)
├── Day 3: Security Rules (Regex, Scoring)
└── Day 4: Dining Elves (State Simulation)

Week 2: Algorithms I
├── Day 2: Pointers (Two Pointers)
├── Day 5: Pointed Star (Geometry)
└── Day 8: Queens (2D Coordinates)

Week 3: Graphs
├── Day 6: Handshakes (BFS)
└── Day 7: Bridges (Eulerian Paths)

Week 4: Advanced
├── Day 9: Cat Lives (Dijkstra)
├── Day 10: Drummers (String Algorithms)
└── Day 11: Bakers (Scheduling)
```

### Alternative: By Difficulty

**Beginner:**
1. Day 1 (Nasty Bug)
2. Day 4 (Dining Elves)
3. Day 3 (Security Rules)

**Intermediate:**
4. Day 2 (Pointers)
5. Day 5 (Pointed Star)
6. Day 6 (Handshakes)
7. Day 8 (Queens)

**Advanced:**
8. Day 10 (Drummers)
9. Day 7 (Bridges)
10. Day 9 (Cat Lives)
11. Day 11 (Bakers)

### Alternative: By Topic

**Data Structures:**
- Day 1 → Day 3 → Day 4 (HashMap, ArrayList, Arrays)

**Algorithms:**
- Day 2 (Two Pointers)
- Day 6 → Day 7 → Day 9 (BFS → Eulerian → Dijkstra)

**Mathematics:**
- Day 5 (Geometry)
- Day 8 (Coordinate Math)

**Strings:**
- Day 10 (String Algorithms)

**Advanced:**
- Day 11 (Scheduling, DAGs)

---

## Common Patterns Across Days

### Pattern 1: File Parsing
```java
BufferedReader reader = new BufferedReader(new FileReader(args[0]));
String line;
while ((line = reader.readLine()) != null && !line.isEmpty()) {
    String[] parts = line.split(",");
    // Process parts
}
reader.close();
```
**Used in:** All days

### Pattern 2: HashMap Counting
```java
Map<K, Integer> count = new HashMap<>();
count.merge(key, 1, Integer::sum);
```
**Used in:** Days 1, 3, 7

### Pattern 3: Pairwise Comparison
```java
for (int i = 0; i < n; i++) {
    for (int j = i + 1; j < n; j++) {
        // Compare items[i] with items[j]
    }
}
```
**Used in:** Days 8, 10

### Pattern 4: Graph Adjacency List
```java
Map<String, List<String>> graph = new HashMap<>();
graph.computeIfAbsent(a, k -> new ArrayList<>()).add(b);
```
**Used in:** Days 6, 7

### Pattern 5: BFS Template
```java
Queue<T> queue = new LinkedList<>();
Set<T> visited = new HashSet<>();
queue.offer(start);
visited.add(start);

while (!queue.isEmpty()) {
    T current = queue.poll();
    for (T neighbor : getNeighbors(current)) {
        if (!visited.contains(neighbor)) {
            visited.add(neighbor);
            queue.offer(neighbor);
        }
    }
}
```
**Used in:** Days 6, 9

### Pattern 6: Priority Queue Scheduling
```java
PriorityQueue<Task> pq = new PriorityQueue<>(comparator);
while (!pq.isEmpty()) {
    Task t = pq.poll();
    // Process, possibly add new tasks
}
```
**Used in:** Days 9, 11

---

## Resources

### Java Documentation
- [HashMap](https://docs.oracle.com/javase/8/docs/api/java/util/HashMap.html)
- [PriorityQueue](https://docs.oracle.com/javase/8/docs/api/java/util/PriorityQueue.html)
- [BufferedReader](https://docs.oracle.com/javase/8/docs/api/java/io/BufferedReader.html)
- [Pattern (Regex)](https://docs.oracle.com/javase/8/docs/api/java/util/regex/Pattern.html)

### Algorithm References
- [Dijkstra's Algorithm](https://en.wikipedia.org/wiki/Dijkstra%27s_algorithm)
- [Breadth-First Search](https://en.wikipedia.org/wiki/Breadth-first_search)
- [Eulerian Path](https://en.wikipedia.org/wiki/Eulerian_path)
- [Shoelace Formula](https://en.wikipedia.org/wiki/Shoelace_formula)
- [Critical Path Method](https://en.wikipedia.org/wiki/Critical_path_method)

### Practice Platforms
- [LeetCode](https://leetcode.com/) - Algorithm practice
- [HackerRank](https://www.hackerrank.com/) - Java and algorithms
- [GeeksforGeeks](https://www.geeksforgeeks.org/) - Tutorials and explanations

### Recommended LeetCode Problems

| Day | Related Problems |
|-----|------------------|
| 2 | #1 Two Sum, #167 Two Sum II |
| 5 | #2028 Find Missing Observations |
| 6 | #994 Rotting Oranges, #127 Word Ladder |
| 7 | #332 Reconstruct Itinerary |
| 8 | #51 N-Queens, #52 N-Queens II |
| 9 | #1631 Path With Minimum Effort, #743 Network Delay Time |
| 10 | #718 Maximum Length of Repeated Subarray, #14 Longest Common Prefix |
| 11 | #207 Course Schedule, #210 Course Schedule II |

---

## Final Notes

### Success Tips

1. **Start with Day 1** - It establishes foundational patterns
2. **Master File I/O** - Used in every problem
3. **Learn HashMap thoroughly** - Core data structure
4. **Understand BFS** - Gateway to graph algorithms
5. **Practice nested loops** - Essential for Days 2, 5, 8, 10
6. **Draw pictures** - Especially for geometry and graphs

### Common Mistakes to Avoid

1. **Not handling empty lines** in file input
2. **Off-by-one errors** in substring indices
3. **Using Set when counting duplicates matters** (Day 7)
4. **Forgetting break/early termination** in loops
5. **Integer overflow** - use long for large products
6. **Not closing file readers**

### Time Management

- Simple days (1, 4): 30-60 minutes
- Medium days (2, 3, 5, 6, 8, 10): 1-2 hours
- Complex days (7, 9, 11): 2-4 hours

Good luck with your learning journey!
