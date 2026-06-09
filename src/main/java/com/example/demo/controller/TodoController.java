package com.example.demo.controller;

import com.example.demo.entity.Todo;
import com.example.demo.mapper.TodoMapper;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
public class TodoController {

    private final TodoMapper todoMapper;

    public TodoController(TodoMapper todoMapper){
        this.todoMapper = todoMapper;
    }
    @GetMapping("/todos")
    public List<Todo> getAll(){
        return todoMapper.findALl();
    }

}
