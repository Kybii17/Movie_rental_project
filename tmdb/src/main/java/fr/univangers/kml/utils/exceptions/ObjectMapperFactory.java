package fr.univangers.kml.utils.exceptions;

import com.fasterxml.jackson.databind.ObjectMapper;

public class ObjectMapperFactory {
    private static final ObjectMapper mapper = new ObjectMapper();

    private ObjectMapperFactory() {}

    public static ObjectMapper instance() {
        return mapper;
    }
}
