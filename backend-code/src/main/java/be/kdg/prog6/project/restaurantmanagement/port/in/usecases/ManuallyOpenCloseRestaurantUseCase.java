package be.kdg.prog6.project.restaurantmanagement.port.in.usecases;

import be.kdg.prog6.project.restaurantmanagement.port.in.command.ManuallyOpenCloseRestaurantCommand;

public interface ManuallyOpenCloseRestaurantUseCase {
    public void manuallyClose(ManuallyOpenCloseRestaurantCommand command);
    public void manuallyOpen(ManuallyOpenCloseRestaurantCommand command);
    public void resetManualStatus(ManuallyOpenCloseRestaurantCommand command);
    public boolean isRestaurantOpen(ManuallyOpenCloseRestaurantCommand command);

}
