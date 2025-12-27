package com.examly.springapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.examly.springapp.model.TaskStatusLog;

@Repository
public interface TaskStatusLogRepository extends JpaRepository<TaskStatusLog,Integer>{
    List<TaskStatusLog> findByTaskId(int taskId);
    
    @Query("SELECT tsl FROM TaskStatusLog tsl WHERE tsl.oldStatus = :oldStatus")
    List<TaskStatusLog> findByOldStatus(@Param("oldStatus") String oldStatus);
}
