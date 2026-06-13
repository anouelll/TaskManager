package ej.spring.rev.dtos;

import ej.spring.rev.enums.Priority;
import ej.spring.rev.enums.TaskStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TaskDTO {

    
    private Long id;
    private String title;
    private String description;
    private TaskStatus taskStatus;
    private Priority priority;
    private Long customerId;
}
