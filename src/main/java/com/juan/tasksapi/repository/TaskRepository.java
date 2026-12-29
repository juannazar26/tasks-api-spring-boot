
package com.juan.tasksapi.repository;

import com.juan.tasksapi.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Integer> {
}
