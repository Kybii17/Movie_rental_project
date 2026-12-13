package fr.univangers.kml;

import fr.univangers.kml.dto.ClientMovieDto;
import fr.univangers.kml.thrift.generated.MovieDto;
import fr.univangers.kml.thrift.generated.MovieService;

import org.apache.thrift.TException;
import org.apache.thrift.protocol.TBinaryProtocol;
import org.apache.thrift.protocol.TProtocol;
import org.apache.thrift.transport.THttpClient;
import org.apache.thrift.transport.TTransport;

/**
 * Apache Thrift RPC client implementation used to send movies directly to ThriftMovieService.
 */
public class ThriftClientMovieServiceImpl implements ClientThriftMovieService {
    private static final String THRIFT_ENDPOINT_URL = "http://localhost:8080/thrift/movies";

    /**
     * Converts a ClientMovieDto to a Thrift MovieDto and invokes the remote addMovie RPC method.
     *
     * @param movie The ClientMovieDto to send
     * @throws Exception If an Apache Thrift transport or protocol error occurs
     */
    @Override
    public void addMovie(ClientMovieDto movie) throws Exception {
        MovieDto thriftDto = mapToThriftDto(movie);

        // Open an HTTP transport connection to the Thrift servlet and execute the RPC call
        try (TTransport transport = new THttpClient(THRIFT_ENDPOINT_URL)) {
            TProtocol protocol = new TBinaryProtocol(transport);
            MovieService.Client client = new MovieService.Client(protocol);
            client.addMovie(thriftDto);
        } catch (TException e) {
            throw new Exception("Erreur de communication avec le service Thrift : " + e.getMessage(), e);
        }
    }

    /**
     * Maps a client-side ClientMovieDto into a generated Thrift MovieDto.
     *
     * @param clientDto The ClientMovieDto to convert
     * @return A populated Thrift MovieDto
     */
    private MovieDto mapToThriftDto(ClientMovieDto clientDto) {
        if (clientDto.getVisualisationDate() == null || clientDto.getVisualisationDate().trim().isEmpty()) {
            return new MovieDto(
                    clientDto.getTitle(),
                    clientDto.getYear(),
                    "",
                    (short) 0
            );
        }
        return new MovieDto(
                clientDto.getTitle(),
                clientDto.getYear(),
                clientDto.getVisualisationDate(),
                (short) Math.round(clientDto.getPoints() * 10)
        );
    }
}