// REST APIs & POSTMAN [ with CRUD]

package com.tekloomy.tektrack;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
//import org.springframework.scheduling.config.Task;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import org.springframework.http.*;

@SpringBootApplication
public class TektrackApplication {

	public static void main(String[] args) {
		SpringApplication.run(TektrackApplication.class, args);
	}

}

@RestController
class HelloController{
	@GetMapping("/hello")
	public String hello(){
		return "Hello from TekTrack !";
	}

	@GetMapping("/hello/{name}")
	public String helloName(@PathVariable String name){
		return "Hello from TekTrack to !" + name ;
	}

}

/*

class Task {
	private String title = "";
	private int prio = 0;
	private char doneS = 'n';

	Task(String title, int prio, char doneS) {
		this.title = title;
		this.prio = prio;
		this.doneS = doneS;
	}

	// Add  getters:
	public String getTitle() { return title; }
	public int getPrio() { return prio; }
	public char getDoneS() { return doneS; }

	public void displayT(){
		System.out.println("Title: "+title+ " | Priority: "+prio+" | Done Status: "+doneS);
	}

}

*/

class Task{
	private int task_id;
	private String title;
	private int priority;
	private String done_status;

	public Task(){

	}

	public Task(String title, int priority,String done_status){
		this.title = title;
		this.priority = priority;
		this.done_status = done_status;
	}

	public int getTask_id() {
		return task_id;
	}

	public void setTask_id(int task_id) {
		this.task_id = task_id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public int getPriority() {
		return priority;
	}

	public void setPriority(int priority) {
		this.priority = priority;
	}

	public String getDone_status() {
		return done_status;
	}

	public void setDone_status(String done_status) {
		this.done_status = done_status;
	}
}

@RestController
@RequestMapping("/task")
class TaskController{
	private final List<Task> tasks = new ArrayList<>();
	private int nextId =1;

	private Task findById(int id){
		for(Task t : tasks){
			if(t.getTask_id()==id){
				return t;
			}
		}
		return null;
	}

	@GetMapping
	public List<Task> getAll(){
		return tasks;
	}

	@GetMapping("/{id}")
	// Read : Select
	public ResponseEntity<Task> getOne(@PathVariable int id){
		Task task = findById(id);
		if(task==null){
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(task);
	}

	@PostMapping
	// Create : Insert
	public ResponseEntity<Task> create(@RequestBody Task task){
		task.setTask_id(nextId);
		nextId++;
		tasks.add(task);
		return ResponseEntity.status(HttpStatus.CREATED).body(task);
	}

	@PutMapping("/{id}")
	// Update
	public ResponseEntity<Task> update(@PathVariable int id, @RequestBody Task updated){
		Task task = findById(id);
		if(task==null){
			return ResponseEntity.notFound().build();
		}
		task.setTitle(updated.getTitle());
		task.setPriority(updated.getPriority());
		task.setDone_status(updated.getDone_status());

		return ResponseEntity.ok(task);
	}

	@DeleteMapping("/{id}")
	// Delete
	public ResponseEntity<Task> delete(@PathVariable int id){
		Task task = findById(id);
		if(task==null){
			return ResponseEntity.notFound().build();
		}
		tasks.remove(task);
		return ResponseEntity.noContent().build();
	}
}

