package state;

import model.TaskStatus;

public interface TaskState {
    TaskStatus changeStatus(TaskStatus newStatus);

    boolean canEditDescription();

    boolean canDelete();
}
