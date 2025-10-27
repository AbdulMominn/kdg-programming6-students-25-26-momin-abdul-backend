package be.kdg.prog6.project.restaurantmanagement.port.in.usecases;

import be.kdg.prog6.project.restaurantmanagement.port.in.command.MarkDishOutOfStockCommand;

public interface MarkDishOutOfStockUseCase {

    public void markOutOfStock(MarkDishOutOfStockCommand command);
}
