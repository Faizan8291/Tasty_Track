package com.tastytracks;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main entry point for Tasty Tracks application
 * 
 * @author TastyTracks Team
 * @version 1.0
 */
@SpringBootApplication
public class TastyTracksApplication {

    public static void main(String[] args) {
        SpringApplication.run(TastyTracksApplication.class, args);
        System.out.println("🍽️ Tasty Tracks Backend is running on http://localhost:8080");
    }
}
