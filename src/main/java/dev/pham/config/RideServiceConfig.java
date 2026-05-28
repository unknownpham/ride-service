package dev.pham.config;

import dev.pham.RideService;
import dev.pham.RideServiceImpl;
import jakarta.xml.ws.Endpoint;
import org.apache.cxf.Bus;
import org.apache.cxf.jaxws.EndpointImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RideServiceConfig {
    @Bean
    public RideService rideService() {
        return new RideServiceImpl();
    }

    @Bean
    public Endpoint rideServiceEndpoint(Bus bus, RideService rideService) {
        var endpoint = new EndpointImpl(bus, rideService);
        endpoint.setImplementorClass(RideService.class);
        endpoint.publish("/ride/process");
        return endpoint;
    }
}
