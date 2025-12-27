package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;

import com.examly.springapp.model.Task;
import com.examly.springapp.model.TaskStatusLog;
import com.examly.springapp.repository.TaskStatusLogRepository;
import com.examly.springapp.service.TaskStatusLogService;

@RestController
@RequestMapping("/api/status-logs")
public class TaskStatusLogController {
    @Autowired
    private TaskStatusLogRepository repo;
    
    @Autowired
    private TaskStatusLogService taskStatusLogService;

    @GetMapping
    public ResponseEntity<List<TaskStatusLog>> getTaskStatusLogs(){
        List<TaskStatusLog> taskStatusLog = repo.findAll();
        if(taskStatusLog.isEmpty()){
            return ResponseEntity.noContent().build();
        }
        return new ResponseEntity<>(taskStatusLog,HttpStatus.OK);
    }
    @DeleteMapping("/{id}")
    public void deleteTaskStatusLog(@PathVariable int id){
        //comment
    }
    @PostMapping
    public ResponseEntity<TaskStatusLog> addTaskStatusLog(@RequestBody TaskStatusLog taskStatusLog)
    {
        try
        {  
            repo.save(taskStatusLog);
            return new ResponseEntity<>(taskStatusLog,HttpStatus.CREATED);
        }
        catch(Exception e)
        {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
        
    }
    @GetMapping("/{id}")
    public ResponseEntity<TaskStatusLog> getTaskStatusLogById(@PathVariable int id)
    {
        TaskStatusLog a=repo.findById(id).orElse(null);
        if(a==null)
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return new ResponseEntity<>(a,HttpStatus.OK);
    }
    @PutMapping("/{id}")
    public ResponseEntity<TaskStatusLog> update(@PathVariable int id,@RequestBody TaskStatusLog taskStatusLog)
    {
        TaskStatusLog a=repo.findById(id).orElse(null);
        if(a!=null){
            a.setNewStatus(taskStatusLog.getNewStatus());
            a.setOldStatus(taskStatusLog.getOldStatus());
            repo.save(a);
            return ResponseEntity.status(HttpStatus.OK).body(a);
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
    @GetMapping("/page/{offset}/{page}")
    public Page<TaskStatusLog> getTaskStatusLogWithPage(@PathVariable int offset,@PathVariable int page)
    {
        Pageable pageable=PageRequest.of(offset,page);
        return repo.findAll(pageable);
    }

    @GetMapping("/task/{id}")
    public ResponseEntity<List<TaskStatusLog>> findByTaskId(@PathVariable int id)
    {
        List<TaskStatusLog> a=repo.findAll();
        if(a==null)
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return new ResponseEntity<>(a,HttpStatus.OK);
    }
    
    @GetMapping("/old/{status}")
    public ResponseEntity<String> getStatusLogsByOldStatus(@PathVariable String status) {
        List<TaskStatusLog> logs = taskStatusLogService.findByOldStatus(status);
        if (logs.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No logs found with oldStatus: " + status);
        }
        return ResponseEntity.ok("Found logs");
    }
}
