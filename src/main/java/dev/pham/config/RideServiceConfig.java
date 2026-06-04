package dev.pham.config;

import dev.pham.ride.RideService;
import dev.pham.ride.RideServiceImpl;
import dev.pham.security.UsernameTokenPasswordCallback;
import jakarta.xml.ws.Endpoint;
import org.apache.cxf.Bus;
import org.apache.cxf.jaxws.EndpointImpl;
import org.apache.cxf.ws.security.wss4j.WSS4JInInterceptor;
import org.apache.wss4j.dom.WSConstants;
import org.apache.wss4j.dom.handler.WSHandlerConstants;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.HashMap;
import java.util.Map;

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
        endpoint.getInInterceptors().add(new WSS4JInInterceptor(getSecurityProperties()));
        endpoint.publish("/ride/process");
        return endpoint;
    }

    private Map<String, Object> getSecurityProperties() {
        var properties = new HashMap<String, Object>();
        properties.put(WSHandlerConstants.ACTION, WSHandlerConstants.USERNAME_TOKEN);
        properties.put(WSHandlerConstants.PASSWORD_TYPE, WSConstants.PW_TEXT);
        properties.put(WSHandlerConstants.PW_CALLBACK_CLASS, UsernameTokenPasswordCallback.class.getName());
        return properties;
    }
}
