package com.tutorial.webflux.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.config.EnableReactiveMongoAuditing;

@Configuration
@EnableReactiveMongoAuditing
public class MongoConfig {
    // Enables @CreatedDate and @LastModifiedDate annotations
}
