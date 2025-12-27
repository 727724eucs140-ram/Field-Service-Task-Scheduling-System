package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.TaskStatusLog;
import com.examly.springapp.repository.TaskStatusLogRepository;

@Service
public class TaskStatusLogServiceImpl implements TaskStatusLogService {
    
    @Autowired
    private TaskStatusLogRepository taskStatusLogRepository;
    
    @Override
    public List<TaskStatusLog> findByOldStatus(String oldStatus) {
        return taskStatusLogRepository.findByOldStatus(oldStatus);
    }
}
