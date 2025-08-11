package com.github.ievhenn.config;

import io.github.cdimascio.dotenv.Dotenv;

public class DotenvInitializer {

    public static void load() {
        Dotenv dotenv = Dotenv.configure()
                .directory(".") // путь к .env
                .ignoreIfMalformed()
                .ignoreIfMissing()
                .load();

        dotenv.entries().forEach(entry ->
                System.setProperty(entry.getKey(), entry.getValue())
        );
    }
}
