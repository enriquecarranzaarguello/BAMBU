package com.example.entregablebambu.service;

import com.example.entregablebambu.entity.Status;
import com.example.entregablebambu.entity.Task;
import org.springframework.data.domain.Page;

public interface TaskService {
    Task create(Task task);
    Page<Task> getTasks(int page, int size, Status status);
    Task update(Long id, Task task);
    void delete (Long id);


}
