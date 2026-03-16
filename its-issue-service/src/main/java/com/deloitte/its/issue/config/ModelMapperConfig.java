package com.deloitte.its.issue.config;

import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuration class for ModelMapper
 * Creates and configures ModelMapper bean for Entity-DTO mapping
 */
@Configuration
public class ModelMapperConfig {

    /**
     * Creates ModelMapper bean with custom configuration
     * 
     * @return Configured ModelMapper instance
     */
    @Bean
    public ModelMapper modelMapper() {
        ModelMapper modelMapper = new ModelMapper();
        
        // Configure matching strategy
        modelMapper.getConfiguration()
                .setMatchingStrategy(MatchingStrategies.STRICT) // Strict matching
                .setSkipNullEnabled(true)                        // Skip null values during mapping
                .setAmbiguityIgnored(false);                     // Don't ignore ambiguous mappings
        
        return modelMapper;
    }
}
