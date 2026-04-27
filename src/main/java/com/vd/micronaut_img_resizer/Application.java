package com.vd.micronaut_img_resizer;

import io.micronaut.context.annotation.Context;
import io.micronaut.context.env.Environment;
import io.micronaut.context.event.StartupEvent;
import io.micronaut.runtime.Micronaut;
import io.micronaut.runtime.event.annotation.EventListener;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class Application {

    private static final Logger LOG = LoggerFactory.getLogger(Application.class);

    @Inject
    private Environment environment;

    public static void main(String[] args) {
        Micronaut.run(Application.class, args);
    }

    @EventListener
    public void onStartup(StartupEvent event) {
        String port = environment.getProperty("micronaut.server.port", String.class, "8080");
        LOG.info("MICRONAUT RESIZER esta corriendo en el puerto: {}", port);
        LOG.info("💛 RUTA APP: http://localhost:{}", port);
    }
}
