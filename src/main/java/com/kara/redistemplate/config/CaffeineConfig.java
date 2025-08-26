package com.kara.redistemplate.config;

import com.github.benmanes.caffeine.cache.Caffeine;
import org.springframework.cache.CacheManager;
import org.springframework.cache.caffeine.CaffeineCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import java.util.concurrent.TimeUnit;

@Configuration
public class CaffeineConfig {

    @Bean
    @Primary
    public CacheManager cacheManager() {
        CaffeineCacheManager cacheManager = new CaffeineCacheManager(
                "T-type-caffeine",
                "X-type-caffeine",
                "Y-type-caffeine"
        );

        cacheManager.setCaffeine(Caffeine.newBuilder()
                .initialCapacity(100)
                .expireAfterWrite(10, TimeUnit.MINUTES)
                .maximumSize(500)
                .recordStats() //Actuator metrics in save.
        );

        return cacheManager;

    }
    @Bean("highPerformanceCacheManager")
    public CacheManager highPerformanceCacheManager() {
        CaffeineCacheManager cacheManager = new CaffeineCacheManager(
                "fast-T-type-caffeine",
                "fast-X-type-caffeine",
                "fast-Y-type-caffeine"
        );

        cacheManager.setCaffeine(Caffeine.newBuilder()
                .initialCapacity(50)
                .expireAfterWrite(5, TimeUnit.MINUTES)
                .expireAfterAccess(2, TimeUnit.MINUTES)
                .maximumSize(200)
                .recordStats()
        );
        return cacheManager;
    }
}