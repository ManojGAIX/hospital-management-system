package com.hospital.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // "file:uploads/" works if the folder is in your project root
        // Use an absolute path if it still fails: "file:C:/hospital-project/uploads/"
        registry.addResourceHandler("/uploads/**")
                .addResourceLocations("file:uploads/") 
                .setCachePeriod(0); // Disable caching for testing
    }
}

