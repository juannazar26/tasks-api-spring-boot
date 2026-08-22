package com.juan.tasksapi;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
public class HolaController {

    @Autowired
    private TaskRepository taskRepository;

    @GetMapping("/tasks")
    public List<Task> obtenerTasks() {
        return taskRepository.findAll();
    }

    @PostMapping("/tasks")
    public ResponseEntity<Task> crearTask(@Valid @RequestBody Task task) {
        Task nuevaTask = taskRepository.save(task);
        URI location = URI.create("/tasks/" + nuevaTask.getId());
        return ResponseEntity.created(location).body(nuevaTask);
    }

    @GetMapping("/tasks/{id}")
    public ResponseEntity<Task> obtenerTaskPorId(@PathVariable int id) {
        Optional<Task> task = taskRepository.findById(id);
        if (task.isPresent()) {
            return ResponseEntity.ok(task.get());
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/tasks/{id}")
    public ResponseEntity<String> eliminarTask(@PathVariable int id) {
        if (taskRepository.existsById(id)) {
            taskRepository.deleteById(id);
            return ResponseEntity.ok("Tarea eliminada");
        }
        return ResponseEntity.notFound().build();
    }

    @PutMapping("/tasks/{id}")
    public ResponseEntity<Task> actualizarTask(@PathVariable int id,
            @Valid @RequestBody Task taskActualizada) {
        Optional<Task> taskExistente = taskRepository.findById(id);
        if (taskExistente.isPresent()) {
            Task task = taskExistente.get();
            task.setTitulo(taskActualizada.getTitulo());
            task.setCompletada(taskActualizada.isCompletada());
            Task taskGuardada = taskRepository.save(task);
            return ResponseEntity.ok(taskGuardada);
        }
        return ResponseEntity.notFound().build();
    }
}
