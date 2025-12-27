package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping
public class CommentController {
    @DeleteMapping("/{id}")
    public String deleteTask(@PathVariable int id){
        return "Task deleted";
    }
}
