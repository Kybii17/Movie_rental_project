package fr.univangers.kml.thrift.server;

import fr.univangers.kml.thrift.generated.MovieService;
import fr.univangers.kml.thrift.service.MovieServiceThriftImpl;

import org.apache.thrift.TProcessor;
import org.apache.thrift.protocol.TBinaryProtocol;
import org.apache.thrift.protocol.TProtocolFactory;

/**
 * HTTP Servlet that exposes the Thrift MovieService on the network 
 * by extending ThriftHttpServletTemplate to handle HTTP requests
 */
public class ThriftMovieServiceServlet extends ThriftHttpServletTemplate {
    public ThriftMovieServiceServlet() {
        super(createProcessor(), createProtocolFactory());
    }

    /**
     * Create a Thrift processor that links the generated Iface to the implementation of the service
     * 
     * @return A TProcessor handling the MovieService requests
     */
    private static TProcessor createProcessor() {
        return new MovieService.Processor<MovieService.Iface>(
            new MovieServiceThriftImpl()
        );
    }

    /**
     * Creates the protocol factory used for data serialization/deserialization
     * 
     * @return A TProtocolFactory instance
     */
    private static TProtocolFactory createProtocolFactory() {
        // Using TBinaryProtocol for efficient binary serialization
        return new TBinaryProtocol.Factory();
    }
}
