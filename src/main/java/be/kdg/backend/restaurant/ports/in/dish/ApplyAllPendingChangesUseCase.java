package be.kdg.backend.restaurant.ports.in.dish;

public interface ApplyAllPendingChangesUseCase {
    void applyAllPendingChanges(ApplyAllPendingChangesCommand command);
}
