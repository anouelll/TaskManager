package ej.spring.rev.services;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ej.spring.rev.dtos.TaskDTO;
import ej.spring.rev.entities.Task;
import ej.spring.rev.enums.Priority;
import ej.spring.rev.enums.TaskStatus;
import ej.spring.rev.exceptions.TaskNotFoundException;
import ej.spring.rev.mappers.TaskMapper;
import ej.spring.rev.redis.RedisService;
import ej.spring.rev.repositories.TaskRepository;
import ej.spring.rev.specification.TaskSpecification;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final TaskMapper taskMapper;
    private final RedisService redisService;

    @Transactional
    public Task createTask(TaskDTO taskDTO) {
        Task task = taskMapper.toTaskEntity(taskDTO);
        return taskRepository.save(task);
    }


    @Cacheable(value = "tasks", key = "#id")
    public TaskDTO getTaskById(Long id) {

        String key = "task:" + id;
        TaskDTO cachedTask = (TaskDTO) redisService.get(key);
        if (cachedTask != null) {
            return cachedTask;
        }
        Task task = taskRepository.findById(id).orElseThrow(() -> new TaskNotFoundException("Task not found"));
        redisService.set(key, taskMapper.toTaskDTO(task), 3600); // Cache for 1 hour
        return taskMapper.toTaskDTO(task);
    }

    @Transactional
    public Task updateTask(Long id, TaskDTO taskDTO) {
        Task existingTask = taskRepository.findById(id).orElseThrow(() -> new TaskNotFoundException("Task not found"));
        existingTask.setTitle(taskDTO.getTitle());
        existingTask.setDescription(taskDTO.getDescription());
        existingTask.setTaskStatus(taskDTO.getTaskStatus());
        existingTask.setPriority(taskDTO.getPriority());
        redisService.delete("task:" + id); // Delete cached task
        return taskRepository.save(existingTask);
    }

    @Transactional
    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
        redisService.delete("task:" + id); // Delete cached task
    }

    public List<TaskDTO> getAllTasks(){
        return taskRepository.getAllTasks();
    }

    @Cacheable(value = "tasksByCustomer", key = "#customerId + '-' + #page + '-' + #size")
    public List<TaskDTO> getTasksByCustomerId(Long customerId, int page, int size) {
        Page<Task> tasks = taskRepository.findByCustomerIdOrderByCreatedAtDesc(customerId,PageRequest.of(page,size));
        return tasks.stream().map(taskMapper::toTaskDTO).collect(Collectors.toList());
    }

    public Page<TaskDTO> searchTask(TaskStatus taskStatus, Priority priority, LocalDate dueDate, int page, int size) {
        return taskRepository.findAll(
            TaskSpecification.hasStatus(taskStatus)
            .and(TaskSpecification.hasPriority(priority))
            .and(TaskSpecification.hasDueDate(dueDate)),
            PageRequest.of(page, size)
        ).map(taskMapper::toTaskDTO);
    }
} 
