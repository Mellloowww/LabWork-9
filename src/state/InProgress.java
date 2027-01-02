package state;

import model.TaskStatus;

public class InProgress implements TaskState {

    @Override
    public TaskStatus changeStatus(TaskStatus newStatus) {
        if (newStatus == TaskStatus.DONE) {
            return newStatus;
        }
        throw new IllegalStateException(
                "Задачу в работе можно только завершить. ");
    }

    @Override
    public boolean canEditDescription() {
        return false;
    }

    @Override
    public boolean canDelete() {
        return false;
    }
}
