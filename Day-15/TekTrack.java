// SECURITY BASICS: REGISTER, LOGIN & PROTECTED ENDPOINTS

package com.tekloomy.tektrack;

import java.util.*;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.web.bind.annotation.*;

import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.*;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.security.web.SecurityFilterChain;

import org.springframework.security.config.*;

import org.springframework.stereotype.Service;

import org.springframework.context.annotation.*;

import org.springframework.http.*;

import jakarta.validation.constraints.*;
import jakarta.validation.Valid;
import jakarta.persistence.*;


@SpringBootApplication
public class TektrackApplication {

	public static void main(String[] args) {

		SpringApplication.run(TektrackApplication.class, args);
	}
}

@RestController
@RequestMapping("/tasks")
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

@Entity
@Table(name="users")
class AppUser{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int u_id;
	private String username;
	private String password;
	private String role;

	public AppUser(){

	}

	public AppUser(String username, String password,String role){
		this.username = username;
		this.password = password;
		this.role = role;
	}

	public int getU_id() {
		return u_id;
	}

	public void setU_id(int u_id) {
		this.u_id = u_id;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}
}

interface TaskRepository extends JpaRepository<Task, Integer> {
	List<Task> findByDoneStatusIgnoreCase(String doneStatus);
}

interface UserRepository extends JpaRepository<AppUser, Integer> {
	Optional<AppUser> findByUsername(String username);
}

class RegisterRequest{
	@NotBlank(message = "Username is required ")
	private String username;

	@NotBlank(message = "Password is required ")
	@Size(min = 5, message = "Password must be at least 5 characters")
	private String password;

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}
}

class ConflictException extends RuntimeException{
	public ConflictException(String msg){
		super(msg);
	}
}

@RestControllerAdvice
class GlobalExceptionHandler{
	@ExceptionHandler(ConflictException.class)
	public ResponseEntity<Map<String,String>> handleConflict(ConflictException ex){
		Map<String,String> body = new HashMap<>();
		body.put("error ", ex.getMessage());

		return ResponseEntity.status(HttpStatus.CONFLICT).body(body);
	}
}

@Service
class AuthService{
	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;

	public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder){
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
	}

	public void register(RegisterRequest request){
		String username = request.getUsername().trim();

		if(userRepository.findByUsername(username).isPresent()){
			throw new ConflictException("Username " + username + "is already taken");
		}

		AppUser user = new AppUser();
		user.setUsername(username);
		user.setPassword(passwordEncoder.encode(request.getPassword()));
		user.setRole("INTERN");
		userRepository.save(user);
	}
}

@RestController
class AuthController{
	private final AuthService service;
	public AuthController(AuthService service){
		this.service = service;
	}

	@PostMapping("/auth/register")
	public ResponseEntity<Map<String,String>> register(@Valid @RequestBody RegisterRequest request){
		service.register(request);
		return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("message","Account created"));
	}

	@GetMapping("/me")
	public Map<String,String> me(Authentication authentication){
		return Map.of("username", authentication.getName());
	}
}

@Service
class AppUserDetailsService implements UserDetailsService{
	private final UserRepository userRepository;

	public AppUserDetailsService(UserRepository userRepository){
		this.userRepository = userRepository;
	}

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException{
		AppUser user = userRepository.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException("User not found "));
		return User.withUsername(user.getUsername()).password(user.getPassword()).roles(user.getRole()).build();
	}

}

@Configuration
class SecurityConfig{
	@Bean
	public PasswordEncoder passwordEncoder(){
		return new BCryptPasswordEncoder();
	}

	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
		http.csrf(csrf -> csrf.disable()).authorizeHttpRequests(auth -> auth.requestMatchers("/auth/**","/error").permitAll().requestMatchers(HttpMethod.DELETE, "/tasks/**").hasRole("ADMIN").anyRequest().authenticated()).httpBasic(Customizer.withDefaults());

		return http.build();
	}
}



