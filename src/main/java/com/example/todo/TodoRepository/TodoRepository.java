package com.example.todo.TodoRepository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.todo.Model.TodoModel;

public interface TodoRepository extends JpaRepository<TodoModel, Long> {
    

}
