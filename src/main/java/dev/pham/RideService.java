package dev.pham;

import dev.pham.dto.RideRequest;
import dev.pham.dto.RideResponse;
import jakarta.jws.WebService;

@WebService(
        name = "RideService",
        portName = "RideServicePort",
        targetNamespace = "http://dev.pham/ride"
)
public interface RideService {
    RideResponse processRide(RideRequest rideRequest);
}
