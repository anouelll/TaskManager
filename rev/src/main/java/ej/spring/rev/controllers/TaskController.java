package ej.spring.rev.controllers;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.security.core.parameters.P;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import ej.spring.rev.dtos.TaskDTO;
import ej.spring.rev.entities.Task;
import ej.spring.rev.enums.Priority;
import ej.spring.rev.enums.TaskStatus;
import ej.spring.rev.services.TaskService;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@RestController
public class TaskController {

    private final TaskService taskService;

    @PostMapping("/tasks/create")
    public Task createTask(@RequestBody TaskDTO taskDTO) {
        return taskService.createTask(taskDTO);
    }

    @GetMapping("/tasks/{id}")
    public TaskDTO getTaskById(@P("id") Long id) {
        return taskService.getTaskById(id);
    }

    @DeleteMapping("/tasks/{id}")
    public void deleteTask(@P("id") Long id) {
        taskService.deleteTask(id);
    }

    @PutMapping("/tasks/{id}")
    public Task updateTask(@P("id") Long id, @RequestBody TaskDTO taskDTO) {
        return taskService.updateTask(id, taskDTO);
    }

    @GetMapping("/tasks")
    public List<TaskDTO> getAllTasks() {
        return taskService.getAllTasks();
    }

    @GetMapping("/tasks/search")
    public Page<TaskDTO> searchTasks(@RequestParam(required = false) TaskStatus status,
            @RequestParam(required = false) Priority priority, @RequestParam(required = false) LocalDate dueDate,
            @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
        return taskService.searchTask(status, priority, dueDate, page, size);
    }

}
