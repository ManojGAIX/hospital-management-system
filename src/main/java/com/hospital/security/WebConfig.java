package com.hospital.security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration("hospitalStorageWebConfig")
public class WebConfig implements WebMvcConfigurer {

    @Value("${file.upload-dir}")
    private String uploadDir;

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // Formats paths with file protocol flags required by the OS network pipeline
        String location = uploadDir.endsWith("/") ? uploadDir : uploadDir + "/";
        if (!location.startsWith("file:")) {
            location = "file:" + location;
        }

        registry.addResourceHandler("/uploads/**")
                .addResourceLocations(location);
    }
}

