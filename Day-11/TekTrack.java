// HOW THE WEB WORKS & SPRING BOOT

package com.tekloomy.tektrack;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
//import org.springframework.scheduling.config.Task;
import org.springframework.web.bind.annotation.*;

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

@RestController
class TaskController{
	@GetMapping("/task")
	public Task sampleTask(){
		return new Task("Install jdk",1, 'Y');
	}
}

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
