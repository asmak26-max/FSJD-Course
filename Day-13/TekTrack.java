// SPRING DATA JPA & MySQL [Data Saved even after exiting the App ]
// TekTrack's API now saves to MySQL, with no SQL written by hand

package com.tekloomy.tektrack;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import org.springframework.http.*;
import jakarta.persistence.*;
import org.springframework.data.jpa.repository.JpaRepository;

@SpringBootApplication
public class TektrackApplication {

	public static void main(String[] args) {
		SpringApplication.run(TektrackApplication.class, args);
	}
}

@RestController
@RequestMapping("/task")
class TaskController{
	private final TaskRepository repository;

	public TaskController(TaskRepository repository){
		this.repository = repository;
	}

	@GetMapping
	public List<Task> getAll(){
		return repository.findAll();
	}

	@GetMapping("/pending")
	public List<Task> getPending(){
		return repository.findByDoneStatusIgnoreCase("N");
	}

	@GetMapping("/{id}")
	// Read : Select
	public ResponseEntity<Task> getOne(@PathVariable int id){
		Task task = repository.findById(id).orElse(null);
		if(task==null){
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(task);
	}

	@PostMapping
	// Create : Insert
	public ResponseEntity<Task> create(@RequestBody Task task){
		task.setTask_id(0);
		Task saved = repository.save(task);
		return ResponseEntity.status(HttpStatus.CREATED).body(saved);
	}

	@PutMapping("/{id}")
	// Update
	public ResponseEntity<Task> update(@PathVariable int id, @RequestBody Task updated){
		Task task = repository.findById(id).orElse(null);
		if(task==null){
			return ResponseEntity.notFound().build();
		}
		task.setTitle(updated.getTitle());
		task.setPriority(updated.getPriority());
		task.setDoneStatus(updated.getDoneStatus());

		Task saved = repository.save(task);

		return ResponseEntity.ok(saved);
	}

	@DeleteMapping("/{id}")
	// Delete
	public ResponseEntity<Void> delete(@PathVariable int id){
		if(!repository.existsById(id)){
			return ResponseEntity.notFound().build();
		}
		repository.deleteById(id);

		return ResponseEntity.noContent().build();
	}
}

@Entity
@Table(name="tasks")
class Task{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int task_id;
	private String title;
	private int priority;
	private String doneStatus;

	public Task(){

	}

	public Task(String title, int priority,String doneStatus){
		this.title = title;
		this.priority = priority;
		this.doneStatus = doneStatus;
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

	public String getDoneStatus() {
		return doneStatus;
	}

	public void setDoneStatus(String doneStatus) {
		this.doneStatus = doneStatus;
	}
}

interface TaskRepository extends JpaRepository<Task, Integer> {
	List<Task> findByDoneStatusIgnoreCase(String doneStatus);
}

/*
1.
SPACE in environment config textfield for password + 
SPACE after lines in application.properties  
causes connection error

2.
The NULL in Database is because the JSON sent from Postman
didn't include a key named exactly doneStatus AS IN INTELLIJ TekTrackJAVA FILE  .
*/
