package dev.pham.config;

import dev.pham.ride.RideService;
import dev.pham.ride.RideServiceImpl;
import dev.pham.security.SoapUserService;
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
    public SoapUserService soapUserService() {
        return new SoapUserService();
    }

    @Bean
    public UsernameTokenPasswordCallback usernameTokenPasswordCallback(SoapUserService soapUserService) {
        return new UsernameTokenPasswordCallback(soapUserService);
    }

    @Bean
    public Endpoint rideServiceEndpoint(Bus bus, RideService rideService, UsernameTokenPasswordCallback usernameTokenPasswordCallback) {
        var endpoint = new EndpointImpl(bus, rideService);
        endpoint.setImplementorClass(RideService.class);
        endpoint.getInInterceptors().add(new WSS4JInInterceptor(getSecurityProperties(usernameTokenPasswordCallback)));
        endpoint.publish("/ride/process");
        return endpoint;
    }

    private Map<String, Object> getSecurityProperties(UsernameTokenPasswordCallback usernameTokenPasswordCallback) {
        var properties = new HashMap<String, Object>();
        properties.put(WSHandlerConstants.ACTION, WSHandlerConstants.USERNAME_TOKEN);
        properties.put(WSHandlerConstants.PASSWORD_TYPE, WSConstants.PW_TEXT);
        properties.put(WSHandlerConstants.PW_CALLBACK_REF, usernameTokenPasswordCallback);
        return properties;
    }
}
