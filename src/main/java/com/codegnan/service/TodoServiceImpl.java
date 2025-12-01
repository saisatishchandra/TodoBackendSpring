package com.codegnan.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.codegnan.Model.Todo;
import com.codegnan.repository.TodoRepository;

@Service
public class TodoServiceImpl implements TodoService{
	@Autowired
	private TodoRepository repo;
	@Override
	public List<Todo> getAlltodos() {
		
		return repo.findAll();
	}

	@Override
	public Todo getTodoById(Long id) {
		
		return repo.findById(id).orElseThrow(()->new RuntimeException("User Not Found"));
	}

	@Override
	public Todo addTodo(Todo todo) {
		
		return repo.save(todo);
	}

	@Override
	public Todo editById(Long id, Todo todo) {
		Todo td=getTodoById(id);
		td.setTitle(todo.getTitle());
		td.setDescription(todo.getDescription());
		td.setCompleted(todo.getCompleted());
		repo.save(td);
		return td;
	}

	@Override
	public void deleteById(Long id) {
		repo.deleteById(id);
		
	}

	@Override
	public Todo toggleStatus(Long id) {
		Todo td=getTodoById(id);
		td.setCompleted(!td.getCompleted());
		return repo.save(td);
	}

	
	
	
}
