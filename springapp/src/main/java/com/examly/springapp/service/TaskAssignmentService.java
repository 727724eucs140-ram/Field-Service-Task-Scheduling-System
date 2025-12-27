package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.TaskAssignment;

public interface TaskAssignmentService {
    List<TaskAssignment> findByUserId(int userId);
}
