package com.juan.tasksapi.controller;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import com.juan.tasksapi.entity.Task;
import com.juan.tasksapi.service.TaskService;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.juan.tasksapi.dto.TaskRequest;
@RestController
public class TaskController {

    @Autowired
    private TaskService taskService;

    @GetMapping("/tasks")
    public List<Task> obtenerTasks() {
        return taskService.obtenerTasks();
    }

    @GetMapping("/tasks/{id}")
    public ResponseEntity<Task> obtenerTaskPorId(@PathVariable int id) {

        Optional<Task> task = taskService.obtenerTaskPorId(id);

        if (task.isPresent()) {
            return ResponseEntity.ok(task.get());
        }

        return ResponseEntity.notFound().build();
    }

    @PostMapping("/tasks")
public ResponseEntity<Task> crearTask(@Valid @RequestBody TaskRequest request) {
    Task task = new Task(0, request.titulo(), request.completada());
    Task creada = taskService.crearTask(task);
    return ResponseEntity.status(HttpStatus.CREATED).body(creada);
}

@PutMapping("/tasks/{id}")
public ResponseEntity<Task> actualizarTask(
        @PathVariable int id,
        @Valid @RequestBody TaskRequest request) {

    Task task = new Task(id, request.titulo(), request.completada());
    Optional<Task> actualizada = taskService.actualizarTask(id, task);

    if (actualizada.isPresent()) {
        return ResponseEntity.ok(actualizada.get());
    }

    return ResponseEntity.notFound().build();
}
    @DeleteMapping("/tasks/{id}")
    public ResponseEntity<String> eliminarTask(@PathVariable int id) {

        if (taskService.eliminarTask(id)) {
            return ResponseEntity.ok("Tarea eliminada");
        }

        return ResponseEntity.notFound().build();
    }
}

