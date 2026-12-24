package com.example.todo.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.todo.Model.TodoModel;
import com.example.todo.Service.TodoService;
import com.example.todo.dto.TodoRequest;

import jakarta.validation.Valid;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;




@RestController // post, get, put, delete
// http://localhost:8080/todos/api/todo/endpoint
// http://localhost:8080/todos/api/cart
@RequestMapping("/api/todo")
public class TodoController {
    private final TodoService todoService;

    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }
    @PostMapping("/posttodo")
    public ResponseEntity<TodoModel> postTodo(@Valid @RequestBody TodoRequest request) {
        TodoModel todo = todoService.postTodo(request); //service
        return ResponseEntity.status(HttpStatus.CREATED).body(todo);
    }
    @GetMapping("/getalltodo")
    public ResponseEntity<List<TodoModel>> getAllTodo() {
        return ResponseEntity.ok(
        todoService.getAllTodo());
    }
    @GetMapping("/gettodobyid/{id}")
   
    public ResponseEntity<TodoModel> getTodoById(@PathVariable Long id) {
            return ResponseEntity.ok(todoService.getTodoById(id));
        }

    @PutMapping("/updatetodo/{id}")
    public ResponseEntity<TodoModel> updateTodo(@PathVariable Long id, @RequestBody TodoRequest request) {
         return ResponseEntity.ok(todoService.updateTodo(id, request));
    }
    @DeleteMapping("/deletetodo/{id}")
    public ResponseEntity<Void> deleteTodo(@PathVariable Long id) {
        todoService.deleteTodo(id);
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/page")
    public ResponseEntity<?> pagination(@PageableDefault(
            page=0,size = 10,sort="id",direction=Sort.Direction.ASC) Pageable pageable){
        return ResponseEntity.ok(todoService.pagination(pageable));
    }

}
