package com.app.shopping;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
@CrossOrigin(origins = "http://localhost:5173")

@RestController
public class TodoController {
	@Autowired
	private TodoRepository todorepo;
	@GetMapping("/todos")
	public List<Todo> getallTodo() {
	
		return todorepo.getTodo() ;
	}
	@PostMapping("/todos")
	public Todo postallTodo(@RequestBody Todo todo) {
		return todorepo.postTodo(todo);
		
	}
	@DeleteMapping("/todos")
	public ResponseEntity<Void> deleteTodo(@RequestBody Todo todo) {
		todorepo.deleteTodo(todo);
		return ResponseEntity.noContent().build();
	}
	@PutMapping("/todos")
	public ResponseEntity<Void> updateTodo(@RequestBody Todo todo){
		todorepo.updateTodo(todo);

		return ResponseEntity.noContent().build();
		
	}
}
