package be.kdg.prog6.project.restaurantmanagement.port.in.usecases;

import be.kdg.prog6.project.restaurantmanagement.port.in.command.MarkDishBackInStockCommand;

public interface MarkDishBackInStockUseCase {
    void markBackInStock(MarkDishBackInStockCommand command);
}
