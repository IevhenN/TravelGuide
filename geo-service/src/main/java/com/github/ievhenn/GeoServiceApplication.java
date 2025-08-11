package com.github.ievhenn;

import com.github.ievhenn.config.DotenvInitializer;
import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class GeoServiceApplication {
    public static void main(String[] args) {
        DotenvInitializer.load();

        SpringApplication.run(GeoServiceApplication.class,args);
    }
}
