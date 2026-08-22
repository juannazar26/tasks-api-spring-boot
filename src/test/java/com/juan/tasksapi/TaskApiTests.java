package com.juan.tasksapi;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class TaskApiTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void obtenerTasks_devuelveOk() throws Exception {
        mockMvc.perform(get("/tasks"))
                .andExpect(status().isOk());
    }

    @Test
    void crearTask_conDatosValidos_devuelve201() throws Exception {
        String json = """
            {
                "titulo": "Tarea de test",
                "completada": false
            }
            """;

        mockMvc.perform(post("/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.titulo").value("Tarea de test"));
    }

    @Test
    void crearTask_conTituloVacio_devuelve400() throws Exception {
        String json = """
            {
                "titulo": "",
                "completada": false
            }
            """;

        mockMvc.perform(post("/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isBadRequest());
    }

    @Test
    void obtenerTaskPorId_queNoExiste_devuelve404() throws Exception {
        mockMvc.perform(get("/tasks/99999"))
                .andExpect(status().isNotFound());
    }
}