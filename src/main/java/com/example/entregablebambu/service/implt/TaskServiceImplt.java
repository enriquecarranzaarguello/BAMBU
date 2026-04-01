package com.example.entregablebambu.service.implt;

import com.example.entregablebambu.entity.Role;
import com.example.entregablebambu.entity.Status;
import com.example.entregablebambu.entity.Task;
import com.example.entregablebambu.entity.User;


import com.example.entregablebambu.repository.TaskRepository;
import com.example.entregablebambu.repository.UserRepository;
import com.example.entregablebambu.service.TaskService;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TaskServiceImplt implements TaskService {
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    // 🔐 Obtener usuario autenticado
    private User getCurrentUser() {
        String username = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
    }

    @Override
    public Task create(Task task) {
        User user = getCurrentUser();
        task.setUser(user);
        return taskRepository.save(task);
    }

    @Override
    public Page<Task> getTasks(int page, int size, Status status) {

        User user = getCurrentUser();
        Pageable pageable = PageRequest.of(page, size);

        if (user.getRole() == Role.ROLE_ADMIN) {
            return (status != null)
                    ? taskRepository.findByStatus(status, (Pageable) pageable)
                    : taskRepository.findAll(pageable);
        }


        return (status != null)
                ? taskRepository.findByUserAndStatus(user, status, (Pageable) pageable)
                : taskRepository.findByUser(user, (Pageable) pageable);
    }

    @Override
    public Task update(Long id, Task task) {
        User user = getCurrentUser();

        Task existing = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarea no encontrada"));


        if (user.getRole() == Role.ROLE_USER&&
                !existing.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("No tienes permiso");
        }

        existing.setTitle(task.getTitle());
        existing.setDescription(task.getDescription());
        existing.setStatus(task.getStatus());

        return taskRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        User user = getCurrentUser();

        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarea no encontrada"));


        if (user.getRole() == Role.ROLE_USER &&
                !task.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Usuario sin  permiso");
        }

        taskRepository.delete(task);
    }

}
