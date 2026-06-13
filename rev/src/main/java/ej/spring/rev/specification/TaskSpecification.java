package ej.spring.rev.specification;

import java.time.LocalDate;

import org.springframework.data.jpa.domain.Specification;

import ej.spring.rev.entities.Task;
import ej.spring.rev.enums.Priority;
import ej.spring.rev.enums.TaskStatus;

public class TaskSpecification {

    public static Specification<Task> hasStatus(TaskStatus status) {
        return (root, query, cb) ->
                status == null
                        ? null
                        : cb.equal(root.get("taskStatus"), status);
    }

    public static Specification<Task> hasPriority(Priority priority) {
        return (root, query, cb) ->
                priority == null
                        ? null
                        : cb.equal(root.get("priority"), priority);
    }

    public static Specification<Task> hasDueDate(LocalDate dueDate) {
        return (root, query, cb) ->
                dueDate == null
                        ? null
                        : cb.equal(root.get("dueDate"), dueDate);
    }
}