
package com.juan.tasksapi.service;

import com.juan.tasksapi.entity.Task;
import com.juan.tasksapi.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    public List<Task> obtenerTasks() {
        return taskRepository.findAll();
    }

    public Optional<Task> obtenerTaskPorId(int id) {
        return taskRepository.findById(id);
    }

    public Task crearTask(Task task) {
        return taskRepository.save(task);
    }

    public boolean eliminarTask(int id) {
        if (taskRepository.existsById(id)) {
            taskRepository.deleteById(id);
            return true;
        }

        return false;
    }

    public Optional<Task> actualizarTask(int id, Task taskActualizada) {

        Optional<Task> taskExistente = taskRepository.findById(id);

        if (taskExistente.isPresent()) {

            Task task = taskExistente.get();

            task.setTitulo(taskActualizada.getTitulo());
            task.setCompletada(taskActualizada.isCompletada());

            return Optional.of(taskRepository.save(task));
        }

        return Optional.empty();
    }
}
