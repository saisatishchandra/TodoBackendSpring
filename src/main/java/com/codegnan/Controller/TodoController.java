package com.codegnan.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.codegnan.Model.Todo;
import com.codegnan.service.TodoService;
@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/todos")
public class TodoController {
	
	private final TodoService todoser;
	
	public TodoController(TodoService todoser) {
		this.todoser = todoser;
		
	}
	
	@GetMapping
	public List<Todo>getAll(){
		return todoser.getAlltodos();
	}
	@GetMapping("/{id}")
   public Todo getTodoById(@PathVariable Long id) {
		
		return todoser.getTodoById(id);
	
}

@PostMapping
public Todo createTodo(@RequestBody Todo todo) {
	return todoser.addTodo(todo);
}
@PutMapping("/{id}")
public Todo edTodo(@PathVariable Long id,@RequestBody Todo todo) {
	return todoser.editById(id, todo);
}

@DeleteMapping("/{id}")
public void deleteTodo(@PathVariable Long id) {
	 todoser.deleteById(id);
	
}

@PatchMapping("/{id}/toggle")
public Todo toggleSet(@PathVariable Long id) {
	return todoser.toggleStatus(id);
}

}
