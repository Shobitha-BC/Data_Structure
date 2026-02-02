import java.util.Queue;
import java.util.LinkedList;
public class Queu{
    public static void main(String[] args)
    {
        Queue<String> taskQueue =new LinkedList<>();
        taskQueue.add("Task 1");
        taskQueue.add("Task 2");
        taskQueue.add("Task 3");
        taskQueue.add("Task 4");
        taskQueue.add("Task 5");
        
        while(!taskQueue.isEmpty()) {
            System.out.println("Processing: " + taskQueue.poll());
        }
    }
}