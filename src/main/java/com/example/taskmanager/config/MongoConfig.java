package com.example.taskmanager.config;

import com.mongodb.ConnectionString;
import com.mongodb.MongoClientSettings;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.data.mongodb.core.MongoTemplate;

@Configuration
public class MongoConfig {

    @Value("${MONGODB_HOST:mongodb}")
    private String mongoHost;

    @Value("${MONGODB_PORT:27017}")
    private String mongoPort;

    @Value("${MONGODB_DATABASE:task_manager}")
    private String mongoDatabase;

    @Bean
    @Primary
    public MongoClient mongoClient() {
        String connectionString = "mongodb://" + mongoHost + ":" + mongoPort + "/" + mongoDatabase;
        System.out.println("=== MONGODB CONNECTION STRING: " + connectionString + " ===");

        ConnectionString connString = new ConnectionString(connectionString);
        MongoClientSettings settings = MongoClientSettings.builder()
                .applyConnectionString(connString)
                .build();

        return MongoClients.create(settings);
    }

    @Bean
    @Primary
    public MongoTemplate mongoTemplate() {
        return new MongoTemplate(mongoClient(), mongoDatabase);
    }
}