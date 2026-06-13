package ej.spring.rev.repositories;


import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import ej.spring.rev.dtos.TaskDTO;
import ej.spring.rev.entities.Task;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long>, JpaSpecificationExecutor<Task> {

    Task findByIdAndCustomerId(Long id, Long customerId);
    Page<Task> findByCustomerIdOrderByCreatedAtDesc(Long customerId,Pageable pageable);
    @Query("""
    SELECT new ej.spring.rev.dtos.TaskDTO(
        t.id,
        t.title,
        t.description,
        t.taskStatus,
        t.priority,
        t.customer.id
    )
    FROM Task t
""")
List<TaskDTO> getAllTasks();
}
