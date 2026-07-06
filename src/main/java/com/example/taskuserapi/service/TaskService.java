package com.example.taskuserapi.service;

import com.example.taskuserapi.entity.Task;
import com.example.taskuserapi.entity.User;
import com.example.taskuserapi.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final UserService userService;

    @Autowired
    public TaskService(TaskRepository taskRepository, UserService userService) {
        this.taskRepository = taskRepository;
        this.userService = userService;
    }

    public List<Task> findAllTasks() {
        return taskRepository.findAll();
    }

    // Trả về Task nếu tạo thành công, null nếu assignedTo không tồn tại
    public Task createTask(Task newTask) {
        User assignedUser = userService.findUserById(newTask.getAssignedTo());
        if (assignedUser == null) {
            return null; // báo cho Controller biết user không tồn tại
        }
        taskRepository.findAll().add(newTask);
        return newTask;
    }
}