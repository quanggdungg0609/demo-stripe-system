package com.example.demo_auth_service.domain.pojo;

import java.io.Serializable;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.extern.log4j.Log4j2;

@Log4j2
public abstract class BasePojo implements Serializable {
    private static final ObjectMapper objectMapper = new ObjectMapper();
    
    /**
     * Serializes this object to a JSON string.
     * @return A JSON string representing the object, or null if an error occurs.
     */
    public String toJson() {
        try {
            return objectMapper.writeValueAsString(this);
        } catch (JsonProcessingException e) {
            log.error("Failed to serialize object to JSON: {}", e.getMessage());
            return null;
        }
    }

    /**
     * Deserializes a JSON string into an object of the specified class.
     * @param jsonString The JSON string to deserialize.
     * @param clazz The class to deserialize the JSON into.
     * @param <T> The type of the object.
     * @return An object of type T, or null if an error occurs.
     */
    public static <T extends BasePojo> T fromJson(String jsonString, Class<T> clazz) {
        try {
            return objectMapper.readValue(jsonString, clazz);
        } catch (JsonProcessingException e) {
            log.error("Failed to deserialize JSON to object of type {}: {}", clazz.getSimpleName(), e.getMessage());
            return null;
        }
    }
}
