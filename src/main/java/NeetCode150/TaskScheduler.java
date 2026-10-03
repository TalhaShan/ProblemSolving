package NeetCode150;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

public class TaskScheduler {

    public int leastInterval(char[] tasks, int n) {

        Map<Character, Integer> taskCount = new HashMap<>();

        for (char task : tasks) {
            taskCount.put(task, taskCount.getOrDefault(task, 0) + 1);
        }

        System.out.println("Task counts: " + taskCount);

        PriorityQueue<Integer> heap =
                new PriorityQueue<>((a, b) -> b - a); // descending order

        heap.addAll(taskCount.values());

        System.out.println("Initial heap: " + heap);

        int time = 0;

        while (!heap.isEmpty()) {

            System.out.println("\n==============================");
            System.out.println("Starting new cycle");
            System.out.println("Time before cycle: " + time);
            System.out.println("Heap before cycle: " + heap);

            List<Integer> temp = new ArrayList<>();

            // One cycle contains n + 1 time slots.
            for (int i = 0; i < n + 1; i++) {

                System.out.println("  Slot " + (i + 1) + " of " + (n + 1));

                if (!heap.isEmpty()) {
                    int freq = heap.poll();

                    System.out.println("    Taking task with frequency: " + freq);

                    temp.add(freq);
                } else {
                    System.out.println("    IDLE");
                }
            }

            System.out.println("Temp after cycle: " + temp);
            System.out.println("Heap after taking tasks: " + heap);

            // Decrease frequency because each selected task
            // was executed once during this cycle.
            for (int freq : temp) {

                freq--;

                if (freq > 0) {
                    heap.add(freq);
                }
            }

            System.out.println("Heap after putting remaining tasks back: " + heap);

            // If tasks are still remaining, the complete cycle
            // of n + 1 intervals was required.
            //
            // If heap is empty, this was the final cycle, so
            // we only count the tasks actually executed.
            if (heap.isEmpty()) {
                time += temp.size();

                System.out.println("Final cycle -> time += temp.size(): " + temp.size());
            } else {
                time += n + 1;

                System.out.println("Full cycle -> time += n + 1: " + (n + 1));
            }

            System.out.println("Time after cycle: " + time);
        }

        return time;
    }


    public static void main(String[] args) {

        TaskScheduler scheduler = new TaskScheduler();

        // Example 1
        System.out.println("\n\n========== EXAMPLE 1 ==========");

        char[] tasks1 = {'A', 'A', 'A', 'B', 'B', 'B'};
        int n1 = 2;

        int result1 = scheduler.leastInterval(tasks1, n1);

        System.out.println("\nResult: " + result1);
        System.out.println("Expected: 8");


        // Example 2
        System.out.println("\n\n========== EXAMPLE 2 ==========");

        char[] tasks2 = {'A', 'C', 'A', 'B', 'D', 'B'};
        int n2 = 1;

        int result2 = scheduler.leastInterval(tasks2, n2);

        System.out.println("\nResult: " + result2);
        System.out.println("Expected: 6");


        // Example 3
        System.out.println("\n\n========== EXAMPLE 3 ==========");

        char[] tasks3 = {'A', 'A', 'A', 'B', 'B', 'B'};
        int n3 = 3;

        int result3 = scheduler.leastInterval(tasks3, n3);

        System.out.println("\nResult: " + result3);
        System.out.println("Expected: 10");
    }
}
/*
Simpler No debug version

```
package NeetCode150;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

public class TaskScheduler {

    public int leastInterval(char[] tasks, int n) {
        Map<Character, Integer> taskCount = new HashMap<>();
        for (char task : tasks) {
            taskCount.put(task, taskCount.getOrDefault(task, 0) + 1);
        }

        PriorityQueue<Integer> heap = new PriorityQueue<>((a, b) -> b - a); //descending order
//        for(int count : taskCount.values()){
//            pq.offer(count);
//        }

        heap.addAll(taskCount.values());

        int time = 0;

        while (!heap.isEmpty()) {
            List<Integer> temp = new ArrayList<>();

            for (int i = 0; i < n + 1; i++) {  //cycles for interval a-b->idle->a->b->idle->a  //n=2 (a,a,a,b,b)
                if (!heap.isEmpty()) {
                    temp.add(heap.poll());
                }
            }

            for (int freq : temp) { //still left something on temp back on heap
                if (--freq > 0) {
                    heap.add(freq);
                }
            }

            time += heap.isEmpty() ? temp.size() : n + 1;
        }

        return time;

    }
}

```
 */
