package dev.pham.ride;

import dev.pham.dto.RideRequest;
import dev.pham.dto.RideResponse;

public class RideServiceImpl implements RideService {
    public RideResponse processRide(RideRequest rideRequest) {
        var response = new RideResponse();

        var accepted = rideRequest != null
                && rideRequest.getRide() != null
                && rideRequest.getRide().getCost() != null
                && rideRequest.getRide().getCost().doubleValue() > 0;

        response.setAccepted(accepted);
        return response;
    }
}
