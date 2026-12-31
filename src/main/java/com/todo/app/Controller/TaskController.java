package com.todo.app.Controller;


import com.todo.app.Dto.TaskDto;
import com.todo.app.Entity.SuccessResponse;
import com.todo.app.Entity.Task;
import com.todo.app.Service.TaskService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/todolist/task")
public class TaskController {


    // adding dependecy
    @Autowired
    TaskService taskService;


    @PostMapping("/create")
    public ResponseEntity<SuccessResponse<Task>> create(@Valid @RequestBody Task task) {
        SuccessResponse<Task> response = taskService.createTask(task);
        if (response.getStatusCode() == HttpStatus.CREATED.value()) {
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<SuccessResponse<Task>> update(@PathVariable Long id,@Valid @RequestBody Task task){
        SuccessResponse<Task> response = taskService.update(id,task);
        if (response.getStatusCode() == HttpStatus.OK.value()){
            return ResponseEntity.status(HttpStatus.OK.value()).body(response);
        }
        else {
            return  ResponseEntity.status(HttpStatus.NOT_FOUND.value()).body(response);
        }

    }

    @GetMapping("/getAll")
    public ResponseEntity<SuccessResponse<List<TaskDto>>> getAll() {
        SuccessResponse<List<TaskDto>> response = taskService.getAll();
        if (response.getStatusCode() == HttpStatus.OK.value()) {
            return ResponseEntity.status(HttpStatus.OK).body(response);
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
    }

    @GetMapping("/getById/{id}")
    public ResponseEntity<SuccessResponse<TaskDto>> getById(@PathVariable Long id) {
        SuccessResponse<TaskDto> response = taskService.getById(id);
        if (response.getStatusCode() == HttpStatus.OK.value()) {
            return ResponseEntity.status(HttpStatus.OK).body(response);
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
    }

    @GetMapping("/pageable")
    public ResponseEntity<SuccessResponse<Page<Task>>> pageable(@RequestParam(defaultValue = "0") int page,
                                                                @RequestParam(defaultValue = "10") int size){
        SuccessResponse<Page<Task>> response = taskService.pageable(page,size);
        if(response.getStatusCode() == HttpStatus.OK.value()){
            return ResponseEntity.status(response.getStatusCode()).body(response);
        }
        else {
            return ResponseEntity.status(response.getStatusCode()).body(response);
        }
    }




}