import java.util.*;

/**
 * TaskScheduler class - manages task scheduling using a PriorityQueue
 * STUDENT TODO: Complete the implementation of this class
 */
public class TaskScheduler {
    private PriorityQueue<Task> taskQueue;
    
    /**
     * Constructor - Initialize the PriorityQueue with your custom Comparator
     * STUDENT TODO: Create a Comparator that orders tasks by:
     *   1. Priority level (lower number = higher priority)
     *   2. Estimated time (shorter tasks first if priority is equal)
     *   3. Task name alphabetically (if both priority and time are equal)
     */
    public TaskScheduler() {
        // TODO: Initialize taskQueue with a custom Comparator
        // Hint: You'll need to compare multiple fields in sequence
            taskQueue = new PriorityQueue<>(new Comparator<Task>() {
                @Override
                public int compare(Task t1, Task t2) {
                    // TODO: Implement three-level comparison
                    // Step 1: Compare priority levels
                    // Step 2: If equal, compare estimated time
                    // Step 3: If still equal, compare names alphabetically
                   // REPLACE THIS

                    int t1Priority = t1.getPriorityLevel();
                    int t2Priority = t2.getPriorityLevel();

                    if(Integer.compare(t1Priority, t2Priority) == 0){

                       int t1ET = t1.getEstimatedMinutes();
                       int t2ET = t2.getEstimatedMinutes();

                        if(Integer.compare(t1ET, t2ET) == 0){
                            String t1Names = t1.getTaskName();
                            String t2Names = t2.getTaskName();
                            return t1Names.compareTo(t2Names);
                        }
                       return Integer.compare(t1ET, t2ET);
                    }
                    return Integer.compare(t1Priority, t2Priority);
                }
            });
        }
    
    /**
     * Adds a task to the scheduler
     * @param t Task to add
     */
    public void addTask(Task t) {
        // TODO: Add the task to the priority queue
        taskQueue.add(t);
    }
    
    /**
     * Gets and removes the next highest priority task
     * @return The next task, or null if queue is empty
     */
    public Task getNextTask() {
        // TODO: Remove and return the highest priority task
        return taskQueue.poll();
    }
    
    /**
     * Gets the next n tasks without removing them
     * @param n Number of tasks to retrieve
     * @return List of next n tasks in priority order
     */
    public List<Task> getNextNTasks(int n) {
        // TODO: Return the next n tasks without removing them from the queue
        // Hint: You'll need to create a temporary copy of the queue
        List<Task> tasks = new ArrayList<>();
        PriorityQueue<Task> tempQueue = new PriorityQueue<>(taskQueue);

        for(int i = 0; i < tasks.size(); i++) {
            if (i == n) {
                tasks.add(tempQueue.poll());
            }
        }

        return tasks;
    }
    
    /**
     * Completes (removes) the highest priority task
     */
    public void completeTask() {
        // TODO: Remove the highest priority task
        taskQueue.remove();
    }
    
    /**
     * Returns the number of remaining tasks
     * @return Number of tasks in queue
     */
    public int getRemainingTasks() {
        // TODO: Return the size of the queue
        return taskQueue.size();
    }
    
    /**
     * Gets all tasks in priority order (for display purposes)
     * This creates a copy to avoid modifying the original queue
     * @return List of tasks in priority order
     */
    public List<Task> getAllTasksInOrder() {
        List<Task> tasks = new ArrayList<>();
        PriorityQueue<Task> tempQueue = new PriorityQueue<>(taskQueue);
        while (!tempQueue.isEmpty()) {
            tasks.add(tempQueue.poll());
        }
        return tasks;
    }
}
