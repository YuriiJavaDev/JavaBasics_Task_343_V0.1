### Your goal is to make the task manager truly universal and easily extensible, capable of handling a wide variety of task types while maintaining a common, unified management logic.

#### - Continuing to develop the abstract Task class with its title field and abstract complete() method, you will now create more specialized versions of it.

#### - Implement two child classes: WorkTask, which will have an additional deadline field, and HomeTask, which will have an additional location field (the location of the task, for example, "kitchen" or "garage").

#### - Next, to ensure proper storage and management, create a TaskRepository interface and a TaskService class that will work exclusively with this interface, independent of the specific repository implementation.

#### - Add tasks of both newly created types to your repository—for example, one WorkTask and one HomeTask. Then, call the appropriate method from TaskService to retrieve all task information and then demonstrate their execution.

#### - Your entire program should work seamlessly with both task types, while the TaskService and TaskRepository logic should use only the high-level Task and TaskRepository abstractions, which will demonstrate the true flexibility and extensibility of your system.

```java
public class Solution {
    public static void main(String[] args) {
        // Create a concrete repository implementation (infrastructure layer)
        TaskRepository repository = new InMemoryTaskRepository();
        
        // Add tasks of different types (at least one of each)
        repository.add(new WorkTask("Prepare report", "Friday 6:00 PM"));
        repository.add(new HomeTask("Wash dishes", "kitchen"));
        
        // The service works only with the repository interface and the abstract Task type
        TaskService service = new TaskService(repository);
        
        // 1) Obtaining and displaying task information
        service.printAllTasksInfo();
        
        System.out.println(); // Empty string for clarity of output
        
        // 2) Demonstrating task completion
        service.completeAllTasks();
    }
}
```
