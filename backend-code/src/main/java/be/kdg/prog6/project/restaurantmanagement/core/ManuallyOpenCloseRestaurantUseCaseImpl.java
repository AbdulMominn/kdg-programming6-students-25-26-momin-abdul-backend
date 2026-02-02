package be.kdg.prog6.project.restaurantmanagement.core;

import be.kdg.prog6.project.restaurantmanagement.domain.Restaurant;
import be.kdg.prog6.project.restaurantmanagement.domain.RestaurantId;
import be.kdg.prog6.project.restaurantmanagement.port.in.command.ManuallyOpenCloseRestaurantCommand;
import be.kdg.prog6.project.restaurantmanagement.port.in.usecases.ManuallyOpenCloseRestaurantUseCase;
import be.kdg.prog6.project.restaurantmanagement.port.out.LoadRestaurantPort;
import be.kdg.prog6.project.restaurantmanagement.port.out.SaveRestaurantPort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ManuallyOpenCloseRestaurantUseCaseImpl implements ManuallyOpenCloseRestaurantUseCase {


    private final LoadRestaurantPort loadRestaurantPort;
    private final List<SaveRestaurantPort> saveRestaurantPorts;


    public ManuallyOpenCloseRestaurantUseCaseImpl(LoadRestaurantPort loadRestaurantPort, List<SaveRestaurantPort> saveRestaurantPorts) {
        this.loadRestaurantPort = loadRestaurantPort;
        this.saveRestaurantPorts = saveRestaurantPorts;
    }

    @Override
    public void manuallyClose(ManuallyOpenCloseRestaurantCommand command) {
        Restaurant restaurant = loadRestaurantPort.loadByRestaurantId(new RestaurantId(command.restaurantId()))
                .orElseThrow(() -> new IllegalArgumentException("Restaurant not found"));
        restaurant.manuallyClose();
        saveRestaurantPorts.forEach(port -> port.save(restaurant));
    }

    @Override
    public void manuallyOpen(ManuallyOpenCloseRestaurantCommand command) {
        Restaurant restaurant = loadRestaurantPort.loadByRestaurantId(new RestaurantId(command.restaurantId()))
                .orElseThrow(() -> new IllegalArgumentException("Restaurant not found"));
        restaurant.manuallyOpen();
        saveRestaurantPorts.forEach(port -> port.save(restaurant));
    }

    @Override
    public void resetManualStatus(ManuallyOpenCloseRestaurantCommand command) {
        Restaurant restaurant = loadRestaurantPort.loadByRestaurantId(new RestaurantId(command.restaurantId()))
                .orElseThrow(() -> new IllegalArgumentException("Restaurant not found"));
        restaurant.resetManualStatus();
        saveRestaurantPorts.forEach(port -> port.save(restaurant));
    }


    @Override
    public boolean isRestaurantOpen(ManuallyOpenCloseRestaurantCommand command) {
        Restaurant restaurant = loadRestaurantPort.loadByRestaurantId(new RestaurantId(command.restaurantId()))
                .orElseThrow(() -> new IllegalArgumentException("Restaurant not found"));
        return restaurant.isOpenNow();
    }


}
