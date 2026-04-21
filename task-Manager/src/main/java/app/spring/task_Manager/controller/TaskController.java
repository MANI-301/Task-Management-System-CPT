package app.spring.task_Manager.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import app.spring.task_Manager.model.Task;
import app.spring.task_Manager.service.TaskService;

@Controller
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // Show all tasks
    @GetMapping
    public String getAllTasks(Model model) {
        model.addAttribute("tasks", taskService.getAllTasks());
        model.addAttribute("newTask", new Task()); // for the create form
        return "tasks";
    }

    // Show single task detail page
    @GetMapping("/{id}")
    public String getTask(@PathVariable Long id, Model model) {
        model.addAttribute("task", taskService.getTask(id));
        return "task-detail";
    }

    // Handle create form submission
    @PostMapping
    public String createTask(Task task) {
        taskService.createTask(task);
        return "redirect:/tasks"; // redirect back to list after save
    }

    // Show edit form
    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("task", taskService.getTask(id));
        return "task-edit";
    }

    // Handle edit form submission
    @PostMapping("/{id}/edit")
    public String updateTask(@PathVariable Long id, Task task) {
        taskService.updateTask(id, task);
        return "redirect:/tasks";
    }

    // Handle delete
    @PostMapping("/{id}/delete")
    public String deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return "redirect:/tasks";
    }
}