package app.spring.task_Manager.respository;

import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;

import app.spring.task_Manager.model.Task;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
  
}
