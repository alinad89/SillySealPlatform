package be.kdg.sillysealplatform.developer.config;

import be.kdg.sillysealplatform.developer.adapters.out.media.CloudinaryFileStorage;
import be.kdg.sillysealplatform.developer.adapters.out.media.CloudinaryImageStorage;
import be.kdg.sillysealplatform.developer.domain.ports.out.media.FileStoragePort;
import be.kdg.sillysealplatform.developer.domain.ports.out.media.ImageStoragePort;
import com.cloudinary.Cloudinary;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Map;

@Configuration
public class MediaConfig {

    @Bean
    Cloudinary cloudinary(@Value("${cloudinary.cloud_name}") String cloud,
                          @Value("${cloudinary.api_key}") String key,
                          @Value("${cloudinary.api_secret}") String secret) {
        return new Cloudinary(Map.of(
                "cloud_name", cloud,
                "api_key", key,
                "api_secret", secret,
                "secure", true
        ));
    }

    @Bean
    public ImageStoragePort imageStoragePort(Cloudinary cloudinary) {
        return new CloudinaryImageStorage(cloudinary, "sillyseal-games");
    }

    @Bean
    public FileStoragePort fileStoragePort(Cloudinary cloudinary) {
        return new CloudinaryFileStorage(cloudinary, "sillyseal-bundles");
    }
}