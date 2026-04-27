package com.vd.micronaut_img_resizer.configuration;

import io.micronaut.context.annotation.ConfigurationProperties;

@ConfigurationProperties("image.optimizer")
public class ImageOptimizerConfiguration {
    private String uploadPath = "C:/temp/uploads";
    private long maxSizeMb = 1;
    private double targetQuality = 0.8;
    private int targetWidth = 1920;
    private int targetHeight = 1080;

    public String getUploadPath() {
        return uploadPath;
    }

    public void setUploadPath(String uploadPath) {
        this.uploadPath = uploadPath;
    }

    public long getMaxSizeMb() {
        return maxSizeMb;
    }

    public void setMaxSizeMb(long maxSizeMb) {
        this.maxSizeMb = maxSizeMb;
    }

    public double getTargetQuality() {
        return targetQuality;
    }

    public void setTargetQuality(double targetQuality) {
        this.targetQuality = targetQuality;
    }

    public int getTargetWidth() {
        return targetWidth;
    }

    public void setTargetWidth(int targetWidth) {
        this.targetWidth = targetWidth;
    }

    public int getTargetHeight() {
        return targetHeight;
    }

    public void setTargetHeight(int targetHeight) {
        this.targetHeight = targetHeight;
    }
}
