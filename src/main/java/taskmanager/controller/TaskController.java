package taskmanager.controller;

import org.springframework.web.bind.annotation.*;
import taskmanager.entity.Category;
import taskmanager.entity.Task;
import taskmanager.entity.User;
import taskmanager.repository.CategoryRepository;
import taskmanager.repository.TaskRepository;
import taskmanager.repository.UserRepository;
import taskmanager.service.TaskImportService;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final TaskImportService taskImportService;
    private final CategoryRepository categoryRepository;

    public TaskController(TaskRepository taskRepository,
                          UserRepository userRepository,
                          TaskImportService taskImportService,
                          CategoryRepository categoryRepository) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
        this.taskImportService = taskImportService;
        this.categoryRepository = categoryRepository;
    }

    @GetMapping
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    @GetMapping("/{id}")
    public Task getTaskById(@PathVariable Long id) {
        return taskRepository.findById(id).orElse(null);
    }

    @PostMapping
    public Task createTask(@RequestBody Task task) {
        return taskRepository.save(task);
    }

    @PostMapping("/user/{userId}")
    public Task createTaskForUser(@PathVariable Long userId, @RequestBody Task task) {
        User user = userRepository.findById(userId).orElse(null);

        if (user == null) {
            return null;
        }

        task.setUser(user);
        return taskRepository.save(task);
    }

    @PostMapping("/category/{categoryId}")
    public Task createTaskForCategory(@PathVariable Long categoryId, @RequestBody Task task) {
        Category category = categoryRepository.findById(categoryId).orElse(null);

        if (category == null) {
            return null;
        }

        task.setCategory(category);
        return taskRepository.save(task);
    }

    @PutMapping("/{id}")
    public Task updateTask(@PathVariable Long id, @RequestBody Task updatedTask) {
        Task task = taskRepository.findById(id).orElse(null);

        if (task == null) {
            return null;
        }

        task.setTitle(updatedTask.getTitle());
        task.setCompleted(updatedTask.isCompleted());
        task.setCategory(updatedTask.getCategory());

        return taskRepository.save(task);
    }

    @DeleteMapping("/{id}")
    public String deleteTask(@PathVariable Long id) {
        if (!taskRepository.existsById(id)) {
            return "Task not found";
        }

        taskRepository.deleteById(id);
        return "Task deleted";
    }

    @GetMapping("/import")
    public String importTasks() {
        return taskImportService.importTasks();
    }
}