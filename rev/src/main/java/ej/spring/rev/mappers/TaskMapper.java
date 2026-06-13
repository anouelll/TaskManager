package ej.spring.rev.mappers;

import org.springframework.stereotype.Component;

import ej.spring.rev.dtos.TaskDTO;
import ej.spring.rev.entities.Customer;
import ej.spring.rev.entities.Task;

@Component
public class TaskMapper {

    public Task toTaskEntity(TaskDTO taskDTO) {
        Task task = new Task();
        task.setTitle(taskDTO.getTitle());
        task.setDescription(taskDTO.getDescription());
        task.setTaskStatus(taskDTO.getTaskStatus());
        task.setPriority(taskDTO.getPriority());

        
        if(taskDTO.getCustomerId() != null){
            Customer customer = new Customer();
            customer.setId(taskDTO.getCustomerId());
            task.setCustomer(customer);
        }
        return task;
    }

    public TaskDTO toTaskDTO(Task task) {
        TaskDTO taskDTO = new TaskDTO();
        taskDTO.setId(task.getId());
        taskDTO.setTitle(task.getTitle());
        taskDTO.setDescription(task.getDescription());
        taskDTO.setTaskStatus(task.getTaskStatus());
        taskDTO.setCustomerId(task.getCustomer().getId());
        taskDTO.setPriority(task.getPriority());
        return taskDTO;
    }

}
