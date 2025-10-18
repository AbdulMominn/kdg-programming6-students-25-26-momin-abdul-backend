package be.kdg.prog6.project;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationStartedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.modulith.core.ApplicationModules;

@SpringBootApplication
public class KdgBackendApplication {
    private static final Logger log = LoggerFactory.getLogger(KdgBackendApplication.class);
    public static void main(String[] args) {
        SpringApplication.run(KdgBackendApplication.class, args);
    }

}
