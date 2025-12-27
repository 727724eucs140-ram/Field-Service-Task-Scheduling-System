package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class TaskStatusLog {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private int id;
    private String oldStatus;
    private String newStatus;

    @ManyToOne
    private Task task;

    public void setTask(Task task){
        this.task=task;
    }

    public Task getTask(){
        return task;
    }
    
    public TaskStatusLog() {
    }
    public TaskStatusLog(String oldStatus, String newStatus) {
        this.oldStatus = oldStatus;
        this.newStatus = newStatus;
        
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getOldStatus() {
        return oldStatus;
    }
    public void setOldStatus(String oldStatus) {
        this.oldStatus = oldStatus;
    }
    public String getNewStatus() {
        return newStatus;
    }
    public void setNewStatus(String newStatus) {
        this.newStatus = newStatus;
    }
    
    
    
}
