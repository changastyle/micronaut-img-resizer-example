package com.vd.micronaut_img_resizer.controller;

import com.vd.micronaut_img_resizer.service.ImageOptimizerService;
import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Get;
import io.micronaut.http.annotation.Post;

@Controller("/api/images")
public class ImageOptimizerController {

    private final ImageOptimizerService imageOptimizerService;

    public ImageOptimizerController(ImageOptimizerService imageOptimizerService) {
        this.imageOptimizerService = imageOptimizerService;
    }

    @Get("/optimize")
    public String optimizeImages() {
        imageOptimizerService.procesarImagenesPesadas();
        return "Optimización de imágenes iniciada. Revisa los logs para ver el progreso.";
    }

    @Get("/status")
    public String status() {
        return "Servicio de optimización de imágenes activo. Usa POST /api/images/optimize para iniciar.";
    }
}
