package state;

import model.TaskStatus;

public class Done implements TaskState {

    @Override
    public TaskStatus changeStatus(TaskStatus newStatus) {
        throw new IllegalStateException(
                "Нельзя изменить статус завершенной задачи.");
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
