package com.sysaid.assignment.domain;

import java.util.*;

public class User {
    private String username;
    private HashSet<UserTask> tasks;

    public User(String username) {
        this.username = username;
        this.tasks = new HashSet<>();
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public Set<UserTask> getTasks() {
        return tasks;
    }

    public void setTasks(HashSet<UserTask> tasks) {
        this.tasks = tasks;
    }

    public void addTask(UserTask task){
        this.tasks.add(task);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return Objects.equals(username, user.username);
    }

    @Override
    public int hashCode() {
        return Objects.hash(username);
    }

    @Override
    public String toString() {
        return "User{" +
                "username='" + username + '\'' +
                ", tasks=" + tasks +
                '}';
    }
}