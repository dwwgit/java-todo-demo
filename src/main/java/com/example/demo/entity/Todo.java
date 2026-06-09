package com.example.demo.entity;

import lombok.Data;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
public class Todo {
    private long id;
    private String title;
    private Integer completed;
    private LocalDateTime createTime;
}
