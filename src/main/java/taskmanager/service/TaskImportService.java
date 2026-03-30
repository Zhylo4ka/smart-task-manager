package taskmanager.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import taskmanager.dto.ExternalTaskDto;
import taskmanager.entity.Task;
import taskmanager.repository.TaskRepository;

@Service
public class TaskImportService {

    private final TaskRepository taskRepository;

    public TaskImportService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public String importTasks() {
        RestTemplate restTemplate = new RestTemplate();

        String url = "https://jsonplaceholder.typicode.com/todos";
        ExternalTaskDto[] externalTasks = restTemplate.getForObject(url, ExternalTaskDto[].class);

        if (externalTasks == null) {
            return "No tasks imported";
        }

        int count = 0;

        for (ExternalTaskDto externalTask : externalTasks) {
            Task task = new Task();
            task.setTitle(externalTask.getTitle());
            task.setCompleted(externalTask.isCompleted());

            taskRepository.save(task);
            count++;
        }

        return "Imported " + count + " tasks";
    }
}