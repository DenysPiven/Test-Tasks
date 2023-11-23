package com.sysaid.assignment.controller;

import com.sysaid.assignment.domain.Task;
import com.sysaid.assignment.service.TaskService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
public class TaskController {

	private final TaskService taskService;

	/**
	 * constructor for TaskController
     */
	public TaskController(TaskService taskService) {
		this.taskService = taskService;
	}


	/**
	 * Fetches top-rated tasks.
	 */
	@GetMapping("/top-rated")
	public Set<Task> getTopRatedTasks() {
		return taskService.getTopRatedTasks();
	}


	/**
	 * Fetches and returns the task of the day.
	 */
	@GetMapping("/task-of-the-day")
	public ResponseEntity<Task> getTaskOfTheDay() {
		Task taskOfTheDay = taskService.getTaskOfTheDay();
		if (taskOfTheDay != null) {
			return ResponseEntity.ok(taskOfTheDay);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	/**
	 * Set and returns the task of the day.
	 */
	@PostMapping("/task-of-the-day/{taskKey}")
	public ResponseEntity<Task> setTaskOfTheDay(@PathVariable String taskKey) {
		if (taskKey == null || taskKey.isEmpty()) {
			return ResponseEntity.badRequest().build();
		}
		Task newTaskOfTheDay = taskService.setTaskOfTheDay(taskKey);
		if (newTaskOfTheDay != null) {
			return ResponseEntity.ok(newTaskOfTheDay);
		} else {
			return ResponseEntity.badRequest().build();
		}
	}

	/**
	 * Create and returns the task of the day.
	 */
	@PostMapping("/task-of-the-day")
	public ResponseEntity<Task> createTaskOfTheDay(@RequestBody Task task) {
		if (!taskService.verifyTask(task)) {
			return ResponseEntity.badRequest().build();
		}
		Task newTaskOfTheDay = taskService.createTaskOfTheDay(task);
		if (newTaskOfTheDay != null) {
			return ResponseEntity.ok(newTaskOfTheDay);
		} else {
			return ResponseEntity.badRequest().build();
		}
	}


	/**
	 * Update and returns the task of the day.
	 */
	@PutMapping("/task-of-the-day")
	public ResponseEntity<Task> updateTaskOfTheDay(@RequestBody Task updatedTask) {
		if (!taskService.verifyTask(updatedTask)) {
			return ResponseEntity.notFound().build();
		}
		Task updated = taskService.updateTaskOfTheDay(updatedTask);
		if (updated != null) {
			return ResponseEntity.ok(updated);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	/**
	 * Remove the task of the day.
	 */
	@DeleteMapping("/task-of-the-day")
	public ResponseEntity<Void> removeTaskOfTheDay() {
		taskService.removeTaskOfTheDay();
		return ResponseEntity.noContent().build();
	}

	/**
	 * Fetches and returns random task.
	 */
	@GetMapping("/task")
	public ResponseEntity<Task> getTask() {
		return ResponseEntity.ok(taskService.getRandomTask());
	}
}