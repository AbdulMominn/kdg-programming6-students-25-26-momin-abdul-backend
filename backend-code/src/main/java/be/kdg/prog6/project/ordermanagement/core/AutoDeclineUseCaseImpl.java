package be.kdg.prog6.project.ordermanagement.core;

import be.kdg.prog6.project.ordermanagement.domain.Order;
import be.kdg.prog6.project.ordermanagement.port.out.LoadOrderPort;
import be.kdg.prog6.project.ordermanagement.port.out.SaveOrderPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class AutoDeclineUseCaseImpl {

    private static final Logger logger = LoggerFactory.getLogger(AutoDeclineUseCaseImpl.class);
    private final LoadOrderPort loadOrderPort;
    private final List<SaveOrderPort> saveOrderPorts;

    public AutoDeclineUseCaseImpl(LoadOrderPort loadOrderPort, List<SaveOrderPort> saveOrderPorts) {
        this.loadOrderPort = loadOrderPort;
        this.saveOrderPorts = saveOrderPorts;
    }

    @Scheduled(fixedRate = 30000) // 30 secs * 1000 ms
    public void checkOverdueOrders() {
        List<Order> overdueOrders = loadOrderPort.loadOverdueOrders();

        for (Order order : overdueOrders) {
            logger.info("Auto-declining overdue order: {}", order.getOrderId());
            order.autoDecline();
            saveOrderPorts.forEach(port -> port.saveOrder(order));
        }
    }
}