package com.sysaid.assignment.domain;

public class UserTask extends Task {
    private TaskStatus status;

    public UserTask() {
        super();
    }

    public UserTask(UserTask userTask) {
        super(userTask);
        this.status = userTask.getStatus();
    }

    public UserTask(Task task, TaskStatus status) {
        super(task);
        this.status = status;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }

    @Override
    public boolean equals(Object o) {
        return super.equals(o);
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

    @Override
    public String toString() {
        return "UserTask{" +
                "key='" + super.getKey() + '\'' +
                ", type='" + super.getType() + '\'' +
                ", activity='" + super.getActivity() + '\'' +
                ", accessibility=" + super.getAccessibility() +
                ", participants=" + super.getParticipants() +
                ", price=" + super.getPrice() +
                ", link='" + super.getLink() + '\'' +
                ", rating='" + super.getRating() +
                ", status='" + this.getStatus() +
                '}';
    }
}
