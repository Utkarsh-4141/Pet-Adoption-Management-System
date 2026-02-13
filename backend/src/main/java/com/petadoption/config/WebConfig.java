package com.petadoption.config;

import java.nio.file.Paths;
import java.nio.file.Path;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.config.annotation.CorsRegistry;

@Configuration
public class WebConfig implements WebMvcConfigurer {

        @Value("${file.upload-dir}")
        private String uploadDir;

        @Override
        public void addResourceHandlers(ResourceHandlerRegistry registry) {

        Path projectRoot = Paths.get(System.getProperty("user.dir")).getParent();
        Path uploadPath = projectRoot.resolve(uploadDir);

        String uploadLocation = uploadPath.toUri().toString();

        registry.addResourceHandler("/images/**")
                .addResourceLocations(
                        uploadLocation,                 // User uploaded images
                        "classpath:/static/images/"     // Sample images
                )
                .setCachePeriod(3600);

        System.out.println("✅ ========================================");
        System.out.println("✅ Image handler configured:");
        System.out.println("✅ Upload directory: " + uploadPath);
        System.out.println("✅ ========================================");
        }


        @Override
        public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**")
                                .allowedOrigins("http://localhost:5173")
                                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                                .allowedHeaders("*")
                                .allowCredentials(true);
        }
}