package Entities;



import java.io.Serializable;

import EntitiesEnum.Status;

public class Task implements Serializable {
    private String title;
    private String description;
    private Status status;

    public Task(String title, String description) {
        this.title = title;
        this.description = description;
        this.status = Status.PENDING;
    }

    public String getTitle() {
        return title;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Task: " + title + " | Description: " + description + " | Status: " + status;
    }
}
