package com.github.ievhenn;

import com.github.ievhenn.config.DotenvInitializer;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MapClientApplication {
    public static void main(String[] args){
        DotenvInitializer.load();
        SpringApplication.run(MapClientApplication.class,args);
    }
}
