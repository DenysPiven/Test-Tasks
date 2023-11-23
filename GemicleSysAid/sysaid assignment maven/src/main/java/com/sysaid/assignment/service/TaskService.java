package com.sysaid.assignment.service;

import com.sysaid.assignment.domain.Task;
import com.sysaid.assignment.domain.TaskType;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import javax.annotation.PostConstruct;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class TaskService {

    @Value("${external.boredapi.baseURL}")
    private String baseUrl;
    private final RestTemplate restTemplate = new RestTemplate();
    private Task taskOfTheDay;
    private final TreeSet<Task> topRatedTasks;

    public TaskService() {
        this.topRatedTasks = new TreeSet<>(Comparator.comparingInt(Task::getRating).reversed());
    }

    @PostConstruct
    public void initializeTasks() {
        Random random = new Random();
        for (int i = 0; i < 10; i++) {
            Task task = getRandomTask();
            task.setRating(random.nextInt(10));
            topRatedTasks.add(task);
        }
    }

    public void addTaskToRated(Task task){
        topRatedTasks.add(task);
    }

    public Set<Task> getTopRatedTasks(){
        return topRatedTasks.stream()
                .limit(10)
                .collect(Collectors.toCollection(LinkedHashSet::new));
    }

    public Task getTaskOfTheDay() {
        return taskOfTheDay;
    }

    @PostConstruct
    @Scheduled(cron = "0 0 0 * * *")
    public void updateTaskOfTheDay() {
        taskOfTheDay = getRandomTask();
    }

    public Task setTaskOfTheDay(String taskKey) {
        this.taskOfTheDay = getTaskByKey(taskKey);
        return this.taskOfTheDay;
    }

    public Task createTaskOfTheDay(Task task) {
        this.taskOfTheDay = task;
        return this.taskOfTheDay;
    }

    public Task updateTaskOfTheDay(Task updatedTask) {
        this.taskOfTheDay = updatedTask;
        return updatedTask;
    }

    public void removeTaskOfTheDay() {
        this.taskOfTheDay = null;
    }

    public boolean checkType(String type) {
        return TaskType.exists(type);
    }

    public boolean verifyTask(Task task) {
        return task != null &&
                task.getKey() != null &&
                task.getType() != null &&
                task.getActivity() != null &&
                task.getAccessibility() != null &&
                task.getParticipants() != null &&
                task.getPrice() != null &&
                this.checkType(task.getType());
    }

    public Task getRatedTask() {
        double random = Math.random();
        int index = 0;
        if (random < 0.20) {
            index = 0;
        } else if (random < 0.40) {
            index = 1;
        } else if (random < 0.50) {
            index = 2;
        } else if (random < 0.55) {
            index = 3;
        } else if (random < 0.60) {
            index = 4;
        } else {
            return getRandomTask();
        }

        return topRatedTasks.stream().skip(index).findFirst().orElseGet(this::getRandomTask);
    }

    public Task getRandomTask() {
        String endpointUrl = baseUrl + "/activity/";
        return restTemplate.getForObject(endpointUrl, Task.class);
    }

    public Task getTaskByKey(String key) {
        String endpointUrl = baseUrl + "/activity?key=" + key;
        return restTemplate.getForObject(endpointUrl, Task.class);
    }

    public Task getTaskByType(String type) {
        String endpointUrl = baseUrl + "/activity?type=" + type;
        return restTemplate.getForObject(endpointUrl, Task.class);
    }

}
