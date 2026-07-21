package com.onlinecomplaint;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
@ConfigurationPropertiesScan
public class OnlineComplaintApplication {

    public static void main(String[] args) {
        SpringApplication.run(OnlineComplaintApplication.class, args);
    }
}
