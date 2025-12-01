package com.codegnan.service;

import java.util.List;

import com.codegnan.Model.Todo;

public interface TodoService{
	
	public List<Todo>getAlltodos();
	
	public Todo getTodoById(Long id);
	
	public Todo addTodo(Todo todo);
	
	public Todo editById(Long id,Todo todo);
	
	public void deleteById(Long id);
	
	public Todo toggleStatus(Long id);

}
