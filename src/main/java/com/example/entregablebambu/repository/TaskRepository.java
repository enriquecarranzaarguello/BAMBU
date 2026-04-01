package com.example.entregablebambu.repository;

import com.example.entregablebambu.entity.Status;
import com.example.entregablebambu.entity.Task;
import com.example.entregablebambu.entity.User;

import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;


import org.springframework.data.domain.Pageable;

public interface TaskRepository extends JpaRepository<Task,Long> {

    Page<Task> findByStatus(Status status, Pageable pageable);


    Page<Task> findByUser(User user, Pageable pageable);


    Page<Task> findByUserAndStatus(User user, Status status, Pageable pageable);
}
