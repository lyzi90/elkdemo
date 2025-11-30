package com.lzhi.elkdemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main Spring Boot application class for the ELK Demo application.
 * 
 * <p>This class serves as the entry point for the application and enables
 * Spring Boot auto-configuration, component scanning, and configuration properties.
 * 
 * <p>The application demonstrates integration with the ELK (Elasticsearch, Logstash, Kibana)
 * stack for centralized logging and provides REST API endpoints for authentication.
 * 
 * <p>To run the application:
 * <pre>{@code
 * java -jar elkdemo-0.0.1-SNAPSHOT.jar
 * }</pre>
 * 
 * <p>Or using Maven:
 * <pre>{@code
 * ./mvnw spring-boot:run
 * }</pre>
 * 
 * @author ELK Demo Team
 * @version 0.0.1-SNAPSHOT
 * @since 1.0
 */
@SpringBootApplication
public class ElkDemoApplication {

    /**
     * Main method that initializes and runs the Spring Boot application.
     * 
     * <p>This method creates the Spring application context, starts the embedded server,
     * and makes the application ready to accept HTTP requests.
     * 
     * <p>The application will run on the default port (8080) unless configured otherwise
     * via application.properties or command-line arguments.
     * 
     * @param args Command-line arguments passed to the application.
     *             Can be used to override configuration properties.
     *             Example: --server.port=9090
     * 
     * @see SpringApplication#run(Class, String...)
     */
    public static void main(String[] args) {
        SpringApplication.run(ElkDemoApplication.class, args);
    }

}
