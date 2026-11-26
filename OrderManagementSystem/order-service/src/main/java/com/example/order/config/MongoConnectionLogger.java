package com.example.order.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Component;

/**
 * Pings MongoDB once at startup and logs the result, so a wrong URI or a blocked
 * Atlas IP address is obvious right away. It never stops the application from starting.
 */
@Component
public class MongoConnectionLogger implements ApplicationRunner {

    private static final Logger log = LoggerFactory.getLogger(MongoConnectionLogger.class);

    private final MongoTemplate mongoTemplate;

    public MongoConnectionLogger(MongoTemplate mongoTemplate) {
        this.mongoTemplate = mongoTemplate;
    }

    @Override
    public void run(ApplicationArguments args) {
        try {
            mongoTemplate.executeCommand("{ ping: 1 }");
            log.info("MongoDB connection OK (database: {})", mongoTemplate.getDb().getName());
        } catch (Exception ex) {
            log.warn("Could not connect to MongoDB: {}. The service is running, but order endpoints will "
                    + "return 503 until the connection works. Check MONGODB_URI and the Atlas Network Access list.",
                    ex.getMessage());
        }
    }
}
