package com.app.shopping;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
@Repository
public class TodoRepository {

  
	 @Autowired
	    private JdbcTemplate jdbcTemplate;

	 public List<Todo> getTodo(){
		String sql="select * from todos";
		 return jdbcTemplate.query(sql,new RowMapper<Todo>() {
			@Override
			public Todo mapRow(ResultSet rs, int rownum) throws SQLException {
				Todo todo =new Todo();
				todo.setId(rs.getInt("id"));
				todo.setTitle(rs.getString("title"));
				todo.setDone(rs.getString("done"));
				todo.setDate(rs.getString("date"));
				return todo;
				
			} 
		});
		
	 }
	 public Todo postTodo(Todo todo){
		
		  LocalDate today = LocalDate.now();
	        System.out.println("Today's date: " + today); 
	        todo.setDate(today+"");
	       String sql="insert into todos(title,done,date)values(?,?,?)";
		  jdbcTemplate.update(sql,todo.getTitle(),todo.isDone(),todo.getDate());
		  System.out.println("Title"+todo.getTitle());
		  System.out.println("Done"+todo.isDone());
		  System.out.println("Date"+todo.getDate());
		 
		 return todo;
	 }
	 
	 public void deleteTodo(Todo todo) {
		 String sql="Delete from todos where id=?";
		 jdbcTemplate.update(sql,todo.getId());
		 System.out.println("Id "+ todo.getId()+" deleted");
	 }
	 
	 public void updateTodo(Todo todo) {
		 String sql="update todos set done=? where id=?";
		 jdbcTemplate.update(sql,todo.isDone(),todo.getId());
		 System.out.println("Id "+todo.getId()+ " updated successfully");
	 }
		 
	 }




      
