package com.vd.micronaut_img_resizer.listener;

import io.micronaut.context.env.Environment;
import io.micronaut.context.event.ApplicationEventListener;
import io.micronaut.context.event.StartupEvent;
import io.micronaut.core.annotation.Order;
import jakarta.inject.Singleton;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
@Order(1)
public class ApplicationStartupListener implements ApplicationEventListener<StartupEvent> {

    private static final Logger LOG = LoggerFactory.getLogger(ApplicationStartupListener.class);

    private final Environment environment;

    // Constructor injection (equivalente a @Autowired en Spring)
    public ApplicationStartupListener(Environment environment) {
        this.environment = environment;
    }

    @Override
    public void onApplicationEvent(StartupEvent event) {
        String port = environment.getProperty("micronaut.server.port", String.class, "8080");
        String appName = environment.getProperty("micronaut.application.name", String.class, "micronaut-img-resizer");

        LOG.info("==========================================");
        LOG.info("{} ESTÁ CORRIENDO", appName.toUpperCase());
        LOG.info("==========================================");
        LOG.info("Puerto: {}", port);
        LOG.info("API Status: http://localhost:{}/api/images/status", port);
        LOG.info("API Optimize: http://localhost:{}/api/images/optimize", port);
        LOG.info("==========================================");
    }
}
