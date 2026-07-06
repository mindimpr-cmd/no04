package com.example.taskuserapi.repository;

import com.example.taskuserapi.entity.Task;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class TaskRepository {

    private final List<Task> tasks = new ArrayList<>();

    public TaskRepository() {
        tasks.add(new Task(1L, "Viết báo cáo tuần", "Tổng hợp tiến độ dự án", "high", 1L));
        tasks.add(new Task(2L, "Fix bug login", "Sửa lỗi đăng nhập sai mật khẩu", "high", 2L));
        tasks.add(new Task(3L, "Thiết kế database", "Vẽ ERD cho hệ thống", "medium", 1L));
        tasks.add(new Task(4L, "Viết unit test", "Test cho module Task", "medium", 3L));
        tasks.add(new Task(5L, "Review code", "Review PR của team", "low", 1L));
        tasks.add(new Task(6L, "Deploy staging", "Deploy bản mới lên staging", "high", 2L));
        tasks.add(new Task(7L, "Cập nhật tài liệu API", "Update Swagger docs", "low", 3L));
        tasks.add(new Task(8L, "Tối ưu query", "Cải thiện performance database", "medium", 2L));
        tasks.add(new Task(9L, "Họp sprint planning", "Lên kế hoạch sprint mới", "medium", 1L));
        tasks.add(new Task(10L, "Sửa lỗi UI mobile", "Fix layout bị vỡ trên mobile", "high", 3L));
    }

    public List<Task> findAll() {
        return tasks;
    }
}