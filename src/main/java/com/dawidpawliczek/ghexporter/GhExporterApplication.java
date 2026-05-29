package com.dawidpawliczek.ghexporter;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.service.registry.ImportHttpServices;

@SpringBootApplication
@ImportHttpServices(basePackageClasses = GhClient.class)
public class GhExporterApplication {

    public static void main(String[] args) {
        SpringApplication.run(GhExporterApplication.class, args);
    }

}
