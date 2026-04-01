package com.example.spring_boot_crash_course.config

import com.mongodb.ConnectionString
import com.mongodb.MongoClientSettings
import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Configuration
import org.springframework.data.mongodb.config.AbstractMongoClientConfiguration

@Configuration
class MongoConfig : AbstractMongoClientConfiguration() {

    @Value($$"${spring.data.mongodb.uri}") // from gradle.properties
    private lateinit var connectionString: String

    override fun getDatabaseName(): String {
        return ConnectionString(connectionString).database ?: "notes"
    }

    override fun mongoClientSettings(): MongoClientSettings {
        return MongoClientSettings.builder()
            .applyConnectionString(ConnectionString(connectionString))
            .build()
    }
}