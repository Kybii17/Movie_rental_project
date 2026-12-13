package fr.univangers.kml.utils.exceptions;

import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * Factory providing a shared singleton instance of Jackson's ObjectMapper.
 */
public class ObjectMapperFactory {
    private static final ObjectMapper mapper = new ObjectMapper();

    /**
     * Private constructor to prevent instantiation of this utility class.
     */
    private ObjectMapperFactory() {}

    /**
     * Returns the singleton ObjectMapper instance.
     *
     * @return the shared ObjectMapper
     */
    public static ObjectMapper instance() {
        return mapper;
    }
}
