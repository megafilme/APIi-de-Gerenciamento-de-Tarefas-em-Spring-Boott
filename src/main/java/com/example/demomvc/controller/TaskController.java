package com.example.demomvc.controller;

import com.example.demomvc.model.Task;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/tasks")
public class TaskController {

    private static final Logger logger = LoggerFactory.getLogger(TaskController.class);
    private final List<Task> tasks = new ArrayList<>();
    private long nextId = 1;

    @GetMapping
    public String listAll(Model model) {
        logger.info("Loading tasks page");
        model.addAttribute("task", new Task());
        model.addAttribute("tasks", tasks);
        return "tasks";
    }

    @PostMapping
    public String create(@ModelAttribute("task") Task task, Model model) {
        logger.info("Received task: title={}, firstName={}, ru={}, dueDate={}", 
            task.getTitle(), task.getFirstName(), task.getRu(), task.getDueDate());
        // Validação manual
        if (task.getTitle() == null || task.getTitle().trim().isEmpty() ||
            task.getFirstName() == null || task.getFirstName().trim().isEmpty() ||
            task.getRu() == null || task.getRu().trim().isEmpty() ||
            task.getDueDate() == null) {
            logger.warn("Invalid task data: title={}, firstName={}, ru={}, dueDate={}", 
                task.getTitle(), task.getFirstName(), task.getRu(), task.getDueDate());
            model.addAttribute("error", "Todos os campos são obrigatórios.");
            model.addAttribute("tasks", tasks);
            return "tasks";
        }
        try {
            task.setId(nextId++);
            task.setCreatedDate(LocalDateTime.of(2025, 10, 15, 23, 13)); // 11:13 PM -03
            tasks.add(task);
            logger.info("Task created with id: {}", task.getId());
            model.addAttribute("tasks", tasks); // Exibe todas as tarefas
            return "tasks"; // Atualiza a página
        } catch (Exception e) {
            logger.error("Error creating task", e);
            model.addAttribute("error", "Erro ao criar tarefa: " + e.getMessage());
            model.addAttribute("tasks", tasks);
            return "tasks";
        }
    }

    @PostMapping(value = "/{id}", params = "_method=PUT")
    public String update(@PathVariable long id, @ModelAttribute("task") Task updatedTask, Model model) {
        logger.info("Updating task with id: {}", id);
        Optional<Task> optionalTask = tasks.stream().filter(t -> t.getId() == id).findFirst();
        if (optionalTask.isPresent()) {
            Task task = optionalTask.get();
            task.setTitle(updatedTask.getTitle());
            task.setFirstName(updatedTask.getFirstName());
            task.setRu(updatedTask.getRu());
            task.setDueDate(updatedTask.getDueDate());
            logger.info("Task updated: {}", task);
        } else {
            logger.warn("Task not found with id: {}", id);
            model.addAttribute("error", "Tarefa não encontrada.");
        }
        model.addAttribute("tasks", tasks);
        return "tasks";
    }

    @PostMapping(value = "/{id}", params = "_method=DELETE")
    public String delete(@PathVariable long id, Model model) {
        logger.info("Deleting task with id: {}", id);
        boolean removed = tasks.removeIf(t -> t.getId() == id);
        if (!removed) {
            logger.warn("Task not found with id: {}", id);
            model.addAttribute("error", "Tarefa não encontrada.");
        }
        model.addAttribute("tasks", tasks);
        return "tasks";
    }
}