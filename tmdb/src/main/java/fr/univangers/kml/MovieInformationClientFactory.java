package fr.univangers.kml;

import fr.univangers.kml.rest.json.TMDbClientImpl;

/**
 * Factory class responsible for providing a singleton instance of MovieInformationClient.
 */
public class MovieInformationClientFactory {
    private static MovieInformationClient client;

    /**
     * Returns the singleton instance of MovieInformationClient.
     * Initializes it with TMDbClientImpl if it has not been created yet.
     *
     * @return the MovieInformationClient instance
     */
    public static MovieInformationClient getClient() {
        if(client == null) {
            client = new TMDbClientImpl();
        }
        return client;
    }
}
