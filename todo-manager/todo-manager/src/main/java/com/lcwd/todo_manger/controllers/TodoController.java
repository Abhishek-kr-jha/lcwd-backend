package com.lcwd.todo_manger.controllers;


import com.lcwd.todo_manger.models.Todo;
import com.lcwd.todo_manger.services.TodoService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;
import java.util.Random;

@RestController
@RequestMapping("/todos")
public class TodoController {

    Logger logger = LoggerFactory.getLogger(TodoController.class);
    @Autowired
    private TodoService todoService;
    Random random = new Random();


    // create todo
    @PostMapping
    public ResponseEntity<Todo> createTodoHandler(@RequestBody Todo todo){
//        String str = null;
//        logger.info("{}",str.length());
        //create todo
        int id = random.nextInt(9999999);
        todo.setId(id);
        // create date with system default current date
        Date CurrentDate = new Date();
        logger.info("Current date: {}",CurrentDate);
        logger.info("todo date {}",todo.getTodoDate());
        todo.setAddedDate(CurrentDate);
        logger.info("create ToDO");
        // call service to create todo

      Todo todo1 =  todoService.createTodo(todo);
        return  new ResponseEntity<>(todo1, HttpStatus.CREATED);

    }

    // get all todo method
    @GetMapping
    public ResponseEntity<List<Todo>>getAllTodoHandler(){

        List<Todo>allTodos = todoService.getAllTodos();
        return new ResponseEntity<>(allTodos,HttpStatus.OK);

    }

    //get single todo
    @GetMapping("/{todoId}")
    public ResponseEntity<Todo>getSingleTodoHandler(@PathVariable int todoId){
      Todo todo =   todoService.getTodo(todoId);
        return  ResponseEntity.ok(todo);

    }

    //update todo
    @PutMapping("/{todoId}")
    public ResponseEntity<Todo>updateTodoHandler(@RequestBody Todo todoWithNewDetails,
                                                 @PathVariable int todoId){
        Todo todo = todoService.upadateTodo(todoId,todoWithNewDetails);
        return  ResponseEntity.ok(todo);


    }
    //Delete todo
    @DeleteMapping("/{todoId}")
    public  ResponseEntity<String> deleteTodo(@PathVariable int todoId){
        todoService.deleteTodo(todoId);
        return ResponseEntity.ok("Todo Successfully Deleted..!!");
    }

    //exception Handler
    @ExceptionHandler(NullPointerException.class)
    public ResponseEntity< String> nullPointerExceptionHandler(NullPointerException ex){
//        System.out.println(ex.getMessage());
//        System.out.println("Null Pointer exception generated");
        return new ResponseEntity<>("Null pointer exception generated " + ex.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);

    }

//    @ExceptionHandler(NumberFormatException.class)
//    public ResponseEntity< String> NumberFormatExceptionHandler(NumberFormatException ex){
//        System.out.println(ex.getMessage());
//        System.out.println("Null Pointer exception generated");
//        return new ResponseEntity<>("NumberFormatException generated " + ex.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
//
//    }
}
