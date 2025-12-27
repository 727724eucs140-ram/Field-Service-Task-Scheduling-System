package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.Task;

public interface TaskService {
    List<Task> findByStatus(String status);
}
