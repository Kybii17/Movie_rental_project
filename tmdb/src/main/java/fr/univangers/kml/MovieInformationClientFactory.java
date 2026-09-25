package fr.univangers.kml;

import fr.univangers.kml.rest.json.TMDbClientImpl;

public class MovieInformationClientFactory {
    private static MovieInformationClient client;

    public static MovieInformationClient getClient() {
        if(client == null) {
            client = new TMDbClientImpl();
        }
        return client;
    }
}
