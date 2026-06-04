package dev.pham.ride;

import dev.pham.dto.RideRequest;
import dev.pham.dto.RideResponse;
import jakarta.jws.WebParam;
import jakarta.jws.WebResult;
import jakarta.jws.WebService;

@WebService(
        name = "RideServicePortType",
        serviceName = "RideService",
        portName = "RideServicePort",
        targetNamespace = "http://dev.pham/ride"
)
public interface RideService {
    @WebResult(name = "rideResponse")
    RideResponse processRide(
            @WebParam(name = "rideRequest") RideRequest rideRequest
    );
}
