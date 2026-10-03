package fr.univangers.kml;

public class ClientVirtualMovieServiceFactory {

    private final static String SERVICE_CLASSNAME = "fr.univangers.kml.RestClientVirtualMovieService";
    private static Class<ClientVirtualMovieService> serviceClass = null;

    private ClientVirtualMovieServiceFactory() {}

    @SuppressWarnings("unchecked")
    private synchronized static Class<ClientVirtualMovieService> getServiceClass() {
        if (serviceClass == null) {
            try {
                serviceClass = (Class<ClientVirtualMovieService>) Class.forName(SERVICE_CLASSNAME);
            } catch (Exception e) {
                throw new RuntimeException("Impossible de charger la classe du service", e);
            }
        }
        return serviceClass;
    }

    public static ClientVirtualMovieService getService() {
        try {
            return getServiceClass().getDeclaredConstructor().newInstance();
        } catch (Exception e) {
            throw new RuntimeException("Impossible d'instancier le service", e);
        }
    }
}