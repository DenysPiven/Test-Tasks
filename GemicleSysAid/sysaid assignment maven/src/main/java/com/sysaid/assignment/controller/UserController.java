package com.sysaid.assignment.controller;

import com.sysaid.assignment.domain.TaskStatus;
import com.sysaid.assignment.domain.UserTask;
import com.sysaid.assignment.service.TaskService;
import com.sysaid.assignment.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
public class UserController {

    private final UserService userService;
    private final TaskService taskService;

    /**
     * constructor for UserController
     */
    public UserController(UserService userService, TaskService taskService) {
        this.userService = userService;
        this.taskService = taskService;
    }

    /**
     * gets random tasks for the user
     *
     * @param username name of the user
     * @param type     type of the task
     * @return set of new tasks for the user
     */
    @PutMapping("/{username}/tasks/new")
    public ResponseEntity<Set<UserTask>> fetchUserNewTasksRandom(@PathVariable("username") String username,
                                                                 @RequestParam(name = "type", required = false) String type,
                                                                 @RequestParam(name = "size", required = false) Integer size) {
        if (!userService.isUser(username) || (type != null && !taskService.checkType(type))) {
            return ResponseEntity.notFound().build();
        }

        Set<UserTask> newTasks = userService.fetchUserTasksRandom(username, type, size);
        return ResponseEntity.ok(newTasks);
    }

    /**
     * gets rated tasks for the user
     *
     * @param username name of the user
     * @return set of new tasks for the user
     */
    @PutMapping("/{username}/tasks/new/rated")
    public ResponseEntity<Set<UserTask>> fetchUserNewTasksRated(@PathVariable("username") String username,
                                                                @RequestParam(name = "size", required = false) Integer size) {
        if (!userService.isUser(username)) {
            return ResponseEntity.notFound().build();
        }

        Set<UserTask> newTasks = userService.fetchRatedUserTasks(username, size);
        return ResponseEntity.ok(newTasks);
    }

    /**
     * gets all of user's tasks or a specific task if a key is provided.
     *
     * @param username name of the user
     * @return ResponseEntity containing the set of tasks or a specific task
     */
    @GetMapping("/{username}/tasks")
    public ResponseEntity<Set<UserTask>> getUserTasks(@PathVariable("username") String username) {
        if (!userService.isUser(username)) {
            return ResponseEntity.notFound().build();
        }

        Set<UserTask> tasks = userService.getUserTasks(username);
        return ResponseEntity.ok(tasks);
    }

    /**
     * gets the wishlist of user's tasks
     *
     * @param username name of the user
     * @return set of tasks in the user's wishlist
     */
    @GetMapping("/{username}/tasks/wishlist")
    public ResponseEntity<Set<UserTask>> getUserWishList(@PathVariable("username") String username) {
        return getUserTasksByStatus(username, TaskStatus.WISHLIST);
    }

    /**
     * gets the set of user's completed tasks
     *
     * @param username name of the user
     * @return set of user's completed tasks
     */
    @GetMapping("/{username}/tasks/completed")
    public ResponseEntity<Set<UserTask>> getUserCompletedTasks(@PathVariable("username") String username) {
        return getUserTasksByStatus(username, TaskStatus.COMPLETED);
    }

    /**
     * gets the set of user's pended tasks
     *
     * @param username name of the user
     * @return set of user's pended tasks
     */
    @GetMapping("/{username}/tasks/pended")
    public ResponseEntity<Set<UserTask>> getUserPendedTasks(@PathVariable("username") String username) {
        return getUserTasksByStatus(username, TaskStatus.PENDING);
    }

    /**
     * gets the set of tasks by status for a user
     *
     * @param username name of the user
     * @param status   status of the task
     * @return set of tasks with specific status
     */
    private ResponseEntity<Set<UserTask>> getUserTasksByStatus(String username, TaskStatus status) {
        if (!userService.isUser(username)) {
            return ResponseEntity.notFound().build();
        }

        Set<UserTask> tasks = userService.getUserTasksByStatus(username, status);
        return ResponseEntity.ok(tasks);
    }

    /**
     * adds a task to the wish list of the user.
     *
     * @param username name of the user
     * @param taskKey  the key of the task to add
     * @return ResponseEntity indicating the outcome of the operation
     */
    @PostMapping("/{username}/tasks/{taskKey}/mark-as-wishlist")
    public ResponseEntity<?> markUserTaskAsWishlist(@PathVariable("username") String username,
                                                    @PathVariable("taskKey") String taskKey) {
        return updateTaskStatus(username, taskKey, TaskStatus.WISHLIST);
    }

    /**
     * marks task as completed for the user.
     *
     * @param username name of the user
     * @param taskKey  the key of the task to add
     * @return ResponseEntity indicating the outcome of the operation
     */
    @PostMapping("/{username}/tasks/{taskKey}/mark-as-completed")
    public ResponseEntity<?> markUserTaskAsCompleted(@PathVariable("username") String username,
                                                     @PathVariable("taskKey") String taskKey) {
        return updateTaskStatus(username, taskKey, TaskStatus.COMPLETED);
    }

    /**
     * mark task as pended of the user.
     *
     * @param username name of the user
     * @param taskKey  the key of the task to add
     * @return ResponseEntity indicating the outcome of the operation
     */
    @PostMapping("/{username}/tasks/{taskKey}/mark-as-pended/")
    public ResponseEntity<?> markUserTaskAsPended(@PathVariable("username") String username,
                                                  @PathVariable("taskKey") String taskKey) {
        return updateTaskStatus(username, taskKey, TaskStatus.PENDING);
    }

    /**
     * updates a task to the specific status of the user.
     *
     * @param username name of the user
     * @param taskKey  the key of the task to add
     * @param status   status of the task
     * @return ResponseEntity indicating the outcome of the operation
     */
    private ResponseEntity<?> updateTaskStatus(String username, String taskKey, TaskStatus status) {
        if (!userService.isUser(username)) {
            return ResponseEntity.notFound().build();
        }

        boolean isUpdated = userService.updateUserTaskStatus(username, taskKey, status);
        if (isUpdated) {
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * gets a task of the user.
     *
     * @param username name of the user
     * @param taskKey  the key of the task to add
     * @return ResponseEntity indicating the outcome of the operation
     */
    @GetMapping("/{username}/tasks/{taskKey}")
    public ResponseEntity<UserTask> getUserTask(@PathVariable String username, @PathVariable String taskKey) {
        if (!userService.isUser(username)) {
            return ResponseEntity.notFound().build();
        }
        UserTask task = userService.getUserTask(username, taskKey);
        if (task != null) {
            return ResponseEntity.ok(task);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * creates a task for the user.
     *
     * @param username name of the user
     * @param newTask  task to create
     * @return ResponseEntity indicating the outcome of the operation
     */
    @PostMapping("/{username}/tasks")
    public ResponseEntity<UserTask> createUserTask(@PathVariable String username,
                                                   @RequestBody UserTask newTask) {
        if (!userService.isUser(username) || !userService.verifyUserTask(newTask)) {
            return ResponseEntity.notFound().build();
        }
        UserTask createdTask = userService.createUserTask(username, newTask);
        if (createdTask != null) {
            return ResponseEntity.ok(createdTask);
        } else {
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * updates a task for the user.
     *
     * @param username name of the user
     * @param taskKey  the key of the task to add
     * @return ResponseEntity indicating the outcome of the operation
     */
    @PutMapping("/{username}/tasks/{taskKey}")
    public ResponseEntity<UserTask> updateUserTask(@PathVariable String username,
                                                   @PathVariable String taskKey,
                                                   @RequestBody UserTask updatedTask) {
        if ((updatedTask.getType() != null && !userService.verifyUserTask(updatedTask))
                || !userService.isUser(username)) {
            return ResponseEntity.notFound().build();
        }
        UserTask updated = userService.updateUserTask(username, taskKey, updatedTask);
        if (updated != null) {
            return ResponseEntity.ok(updated);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * deletes a task of the user.
     *
     * @param username name of the user
     * @param taskKey  the key of the task to add
     * @return ResponseEntity indicating the outcome of the operation
     */
    @DeleteMapping("/{username}/tasks/{taskKey}")
    public ResponseEntity<Void> deleteUserTask(@PathVariable String username, @PathVariable String taskKey) {
        if (!userService.isUser(username)) {
            return ResponseEntity.notFound().build();
        }
        boolean deleted = userService.deleteUserTask(username, taskKey);
        if (deleted) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}