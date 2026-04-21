package app.spring.task_Manager.service;

import java.util.List;

import org.springframework.stereotype.Service;

import app.spring.task_Manager.model.Task;
import app.spring.task_Manager.respository.TaskRepository;

@Service
public class TaskService {

private final TaskRepository taskRepository;

  public TaskService(TaskRepository taskRepository) {
    this.taskRepository = taskRepository;
  }

  public List<Task> getAllTasks() {
    return taskRepository.findAll();
  }
  public Task getTask(Long id) {
    return taskRepository.findById(id).orElse(null);
  }
  public Task createTask(Task task) {
    return taskRepository.save(task);
  }
  public Task updateTask(Long id, Task task) {
    task.setId(id);
    return taskRepository.save(task);
  }
  public void deleteTask(Long id) {
    taskRepository.deleteById(id);
  }
}