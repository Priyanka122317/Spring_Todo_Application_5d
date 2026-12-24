package com.example.todo.Service;

import java.util.List;

import com.example.todo.Model.TodoModel;
import com.example.todo.dto.TodoRequest;

//crud
public interface TodoService {
    // create
    TodoModel postTodo(TodoRequest request);
    // read
    List<TodoModel> getAllTodo();
    TodoModel getTodoById(Long id);
    // update
    TodoModel updateTodo(Long id, TodoRequest request);
    // delete
    void deleteTodo(Long id);








}
