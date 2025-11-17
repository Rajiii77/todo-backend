package com.app.shopping;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

public class Todo {
	@JsonInclude(JsonInclude.Include.NON_NULL)
	@JsonProperty("taskid")
    private int id;
	@JsonProperty("taskname")
    private String title;
	@JsonProperty("taskstatus")
    private String done;
	@JsonProperty("taskdate")
    private String date;

    public Todo() {}

    public Todo(int id, String title, String done) {
        this.id = id;
        this.title = title;
        this.done = done;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String isDone() { return done; }
    public void setDone(String string) { this.done = string; }

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}
}
