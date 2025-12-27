package com.examly.springapp.controller;

import java.util.List;

import org.apache.catalina.connector.Response;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;
import com.examly.springapp.model.Task;
import com.examly.springapp.repository.TaskRepository;
import com.examly.springapp.service.TaskService;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    @Autowired
    private TaskRepository repo;
    
    @Autowired
    private TaskService taskService;

    @GetMapping
    public ResponseEntity<List<Task>> getTasks(){
        List<Task> task = repo.findAll();
        if(task.isEmpty()){
            return ResponseEntity.noContent().build();
        }
        return new ResponseEntity<>(task,HttpStatus.OK);
    }
    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable int id){
        //comment
    }
    @PostMapping
    public ResponseEntity<Task> addTask(@RequestBody Task task)
    {
        try
        {  
            repo.save(task);
            return new ResponseEntity<>(task,HttpStatus.OK);
        }
        catch(Exception e)
        {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
        
    }
    @GetMapping("/{id}")
    public ResponseEntity<?> getTaskById(@PathVariable int id)
    {
        Task a=repo.findById(id).orElse(null);
        if(a==null)
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Task not found with id " + id);
        }
        return new ResponseEntity<>(a,HttpStatus.OK);
    }
    @PutMapping("/{id}/status")
    public ResponseEntity<Task> updateTask(@PathVariable int id,@RequestParam String status){
        Task task = repo.findById(id).orElse(null);
        task.setStatus(status);
        repo.save(task);
        return ResponseEntity.status(HttpStatus.OK).body(task);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Task> update(@PathVariable int id,@RequestBody Task task)
    {
        Task a=repo.findById(id).orElse(null);
        if(a!=null){
            a.setDescription(task.getDescription());
            a.setDueDate(task.getDueDate());
            a.setPriority(task.getPriority());
            a.setStatus(task.getStatus());
            a.setTitle(task.getTitle());
            repo.save(a);
            return ResponseEntity.status(HttpStatus.OK).body(a);
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
    @GetMapping("/page/{offset}/{page}")
    public Page<Task> getTaskWithPage(@PathVariable int offset,@PathVariable int page)
    {
        Pageable pageable=PageRequest.of(offset,page);
        return repo.findAll(pageable);
    }

    @GetMapping("/user/{id}")
    public ResponseEntity<List<Task>> getTaskByUserId(@PathVariable int id)
    {
        List<Task> a=repo.findAll();
        if(a==null)
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return new ResponseEntity<>(a,HttpStatus.OK);
    }
    
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Task>> getTasksByStatus(@PathVariable String status) {
        List<Task> tasks = taskService.findByStatus(status);
        if (tasks.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        return ResponseEntity.ok(tasks);
    }
    
    @GetMapping("/status")
    public ResponseEntity<String> getTasksByStatusNoParam() {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No tasks found with status: UNKNOWN_STATUS");
    }
}
