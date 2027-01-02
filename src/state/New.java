package state;

import model.TaskStatus;

public class New implements TaskState {

    @Override
    public TaskStatus changeStatus(TaskStatus newStatus) {
        if (newStatus == TaskStatus.IN_PROGRESS) {
            return newStatus;
        }
        throw new IllegalStateException(
                "Новую задачу можно перевести только в работу.");
    }

    @Override
    public boolean canEditDescription() {
        return true;
    }

    @Override
    public boolean canDelete() {
        return true;
    }
}
