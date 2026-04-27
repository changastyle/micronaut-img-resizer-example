package com.vd.micronaut_img_resizer.service;

import com.vd.micronaut_img_resizer.configuration.ImageOptimizerConfiguration;
import jakarta.inject.Singleton;
import net.coobird.thumbnailator.Thumbnails;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.stream.Stream;

@Singleton
public class ImageOptimizerService {
    private static final Logger LOG = LoggerFactory.getLogger(ImageOptimizerService.class);
    private static final long ONE_MEGABYTE = 1024 * 1024;

    private final ImageOptimizerConfiguration configuration;

    public ImageOptimizerService(ImageOptimizerConfiguration configuration) {
        this.configuration = configuration;
    }

    public void procesarImagenesPesadas() {
        Path directorio = Paths.get(configuration.getUploadPath());

        if (!Files.exists(directorio) || !Files.isDirectory(directorio)) {
            LOG.error("Error: El directorio no existe -> {}", configuration.getUploadPath());
            return;
        }

        try (Stream<Path> stream = Files.list(directorio)) {
            stream
                .filter(Files::isRegularFile)
                .filter(this::esImagen)
                .filter(p -> {
                    try {
                        return Files.size(p) > (configuration.getMaxSizeMb() * ONE_MEGABYTE);
                    } catch (IOException e) {
                        return false;
                    }
                })
                .forEach(p -> {
                    long pesoActual = 0;
                    try {
                        pesoActual = Files.size(p);
                    } catch (IOException ignored) {}

                    LOG.info("Optimizando: {} ({} MB)", 
                            p.getFileName(), 
                            pesoActual / 1024 / 1024);
                    
                    optimizarImagen(p);
                });

        } catch (IOException e) {
            LOG.error("Error al leer el directorio: {}", e.getMessage());
        }
    }

    private boolean esImagen(Path path) {
        String nombre = path.toString().toLowerCase();
        return nombre.endsWith(".jpg") || 
               nombre.endsWith(".jpeg") || 
               nombre.endsWith(".png") || 
               nombre.endsWith(".bmp") || 
               nombre.endsWith(".gif");
    }

    private void optimizarImagen(Path pathArchivo) {
        try {
            File archivoOriginal = pathArchivo.toFile();
            long tamañoOriginal = archivoOriginal.length();
            
            LOG.debug("-> Ejecutando compresión sobre: {}", pathArchivo.toAbsolutePath());

            // Redimensionar y comprimir la imagen
            Thumbnails.of(archivoOriginal)
                .size(configuration.getTargetWidth(), configuration.getTargetHeight())
                .outputQuality(configuration.getTargetQuality())
                .toFile(archivoOriginal);

            long tamañoNuevo = archivoOriginal.length();
            double reduccion = ((double)(tamañoOriginal - tamañoNuevo) / tamañoOriginal) * 100;

            LOG.info("-> Imagen optimizada: {} - {} MB -> {} MB (reducción: {}%)",
                    pathArchivo.getFileName(),
                    String.format("%.2f", tamañoOriginal / (double)ONE_MEGABYTE),
                    String.format("%.2f", tamañoNuevo / (double)ONE_MEGABYTE),
                    String.format("%.1f", reduccion));

        } catch (IOException e) {
            LOG.error("Error procesando {}: {}", pathArchivo.getFileName(), e.getMessage());
        }
    }
}
