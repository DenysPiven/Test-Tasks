package com.sysaid.assignment.service;

import com.sysaid.assignment.domain.Task;
import com.sysaid.assignment.domain.TaskStatus;
import com.sysaid.assignment.domain.User;
import com.sysaid.assignment.domain.UserTask;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import java.util.function.Supplier;
import java.util.stream.Collectors;

import static java.lang.Math.min;

@Service
public class UserService {

    private final TaskService taskService;
    private final HashSet<User> users = new HashSet<>();

    private static final int MAX_TASKS = 10;

    public UserService(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostConstruct
    public void init() {
        users.add(new User("denys"));
    }

    public boolean checkStatus(TaskStatus status) {
        return Arrays.asList(TaskStatus.values()).contains(status);
    }

    public boolean verifyUserTask(UserTask task) {
        return taskService.verifyTask(task) && checkStatus(task.getStatus());
    }

    public User getUser(String username) {
        return users.stream()
                .filter(user -> user.getUsername().equals(username))
                .findFirst()
                .orElseGet(() -> {
                    User newUser = new User(username);
                    users.add(newUser);
                    return newUser;
                });
    }

    public boolean isUser(String username) {
        return users.stream()
                .anyMatch(user -> user.getUsername().equals(username));
    }

    public Set<UserTask> fetchUserTasksRandom(String username, String type, Integer size) {
        return fetchUserTasks(username, size, () -> {
            if (type != null && !type.isEmpty()) {
                return taskService.getTaskByType(type);
            } else {
                return taskService.getRandomTask();
            }
        });
    }

    public Set<UserTask> fetchRatedUserTasks(String username, Integer size) {
        return fetchUserTasks(username, size, taskService::getRatedTask);
    }

    private Set<UserTask> fetchUserTasks(String username, Integer size, Supplier<Task> taskSupplier) {
        User user = getUser(username);
        Set<UserTask> newTasks = new HashSet<>();

        int tasksSize = size != null ? min(size, MAX_TASKS) : MAX_TASKS;

        while (newTasks.size() < tasksSize) {
            UserTask task = new UserTask(taskSupplier.get(), TaskStatus.PENDING);
            if (!this.getUserTasksByStatus(username, TaskStatus.COMPLETED).contains(task)) {
                newTasks.add(task);
                user.addTask(task);
            }
        }

        return newTasks;
    }

    public Set<UserTask> getUserTasks(String username) {
        User user = getUser(username);
        return new HashSet<>(user.getTasks());
    }

    public Set<UserTask> getUserTasksByStatus(String username, TaskStatus status) {
        User user = getUser(username);
        return user.getTasks().stream()
                .filter(task -> task.getStatus() == status)
                .collect(Collectors.toSet());
    }

    public boolean updateUserTaskStatus(String username, String taskKey, TaskStatus newStatus) {
        User user = getUser(username);
        Optional<UserTask> taskToUpdate = user.getTasks().stream()
                .filter(userTask -> userTask.getKey().equals(taskKey))
                .findFirst();

        if (taskToUpdate.isPresent()) {
            UserTask task = taskToUpdate.get();
            task.setStatus(newStatus);
            if (newStatus == TaskStatus.WISHLIST) {
                task.setRating(task.getRating() + 1);
            } else if (newStatus == TaskStatus.COMPLETED) {
                task.setRating(task.getRating() + 2);
            }
            taskService.addTaskToRated(task);
            return true;
        }
        return false;
    }

    public UserTask getUserTask(String username, String taskKey) {
        User user = getUser(username);
        return user.getTasks().stream()
                .filter(task -> task.getKey().equals(taskKey))
                .findFirst()
                .orElse(null);
    }

    public UserTask createUserTask(String username, UserTask newTask) {
        User user = getUser(username);
        UserTask newUserTask = new UserTask(newTask);

        if (user.getTasks().stream().noneMatch(task -> task.getKey().equals(newUserTask.getKey()))) {
            user.addTask(newUserTask);
            return newUserTask;
        }
        return null;
    }

    public UserTask updateUserTask(String username, String taskKey, UserTask updatedTask) {
        User user = getUser(username);
        Optional<UserTask> existingTask = user.getTasks().stream()
                .filter(task -> task.getKey().equals(taskKey))
                .findFirst();
        if (existingTask.isPresent()) {
            UserTask updatedUserTask = new UserTask(updatedTask);
            user.getTasks().remove(existingTask.get());
            user.addTask(updatedUserTask);
            return updatedUserTask;
        }
        return null;
    }

    public boolean deleteUserTask(String username, String taskKey) {
        User user = getUser(username);
        return user.getTasks().removeIf(userTask -> userTask.getKey().equals(taskKey));
    }
}