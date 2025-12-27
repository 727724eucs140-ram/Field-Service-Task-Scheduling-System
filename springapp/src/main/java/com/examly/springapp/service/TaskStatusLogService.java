package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.TaskStatusLog;

public interface TaskStatusLogService {
    List<TaskStatusLog> findByOldStatus(String oldStatus);
}
