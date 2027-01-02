package model;

import state.TaskState;
import state.New;
import state.InProgress;
import state.Done;

import java.time.LocalDate;

public class Task {
    private String title;
    private String description;
    private LocalDate completionDate;
    private LocalDate createdDate;
    private Priority priority;
    private TaskStatus status;

    public Task(String title, String description,
                LocalDate completionDate, Priority priority) {
        this(title, description, completionDate,
                LocalDate.now(), priority, TaskStatus.NEW);
    }

    public Task(String title, String description,
                LocalDate completionDate, LocalDate createdDate,
                Priority priority, TaskStatus status) {
        this.title = title;
        this.description = description;
        this.completionDate = completionDate;
        this.createdDate = createdDate;
        this.priority = priority;
        this.status = status;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public LocalDate getCompletionDate() {
        return completionDate;
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }

    public Priority getPriority() {
        return priority;
    }

    public TaskStatus getStatus() {
        return status;
    }

    private TaskState getState() {
        switch (status) {
            case NEW:
                return new New();
            case IN_PROGRESS:
                return new InProgress();
            case DONE:
                return new Done();
            default:
                throw new IllegalStateException("Неизвестный статус задачи.");
        }
    }
    public void changeStatus(TaskStatus newStatus) {
        this.status = getState().changeStatus(newStatus);
    }

    public boolean canEditDescription() {
        return getState().canEditDescription();
    }

    public void setDescription(String description) {
        if (!canEditDescription()) {
            throw new IllegalStateException(
                    "Описание можно изменить только у новой задачи."
            );
        }

        this.description = description;
    }

    public boolean canDelete() {
        return getState().canDelete();
    }
    }
