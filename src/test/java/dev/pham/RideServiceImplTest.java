package dev.pham;

import dev.pham.dto.RideInfo;
import dev.pham.dto.RideRequest;
import dev.pham.dto.RideResponse;
import dev.pham.ride.RideServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class RideServiceImplTest {
    private RideServiceImpl service;
    private RideRequest request;
    private RideResponse response;

    @BeforeEach
    void init() {
        service = new RideServiceImpl();
        request = new RideRequest();
    }

    @Test
    void testProcessRide_whenRequestIsNull() {
        response = service.processRide(null);
        assertIsNotAccepted();
    }

    @Test
    void testProcessRide_whenRideIsNull() {
        request.setRide(null);
        response = service.processRide(request);
        assertIsNotAccepted();
    }

    @Test
    void testProcessRide_whenCostIsNull() {
        var ride = new RideInfo();
        ride.setCost(null);
        request.setRide(ride);
        response = service.processRide(request);
        assertIsNotAccepted();
    }

    @Test
    void testProcessRide_whenCostIsNegative() {
        var ride = new RideInfo();
        ride.setCost(BigDecimal.valueOf(-5.52));
        request.setRide(ride);
        response = service.processRide(request);
        assertIsNotAccepted();
    }

    @Test
    void testProcessRide_whenCostIsZero() {
        var ride = new RideInfo();
        ride.setCost(BigDecimal.ZERO);
        request.setRide(ride);
        response = service.processRide(request);
        assertIsNotAccepted();
    }

    @Test
    void testProcessRide_whenCostIsPositive() {
        var ride = new RideInfo();
        ride.setCost(BigDecimal.TEN);
        request.setRide(ride);
        response = service.processRide(request);
        assertIsAccepted();
    }

    private void assertIsNotAccepted() {
        assertNotNull(response);
        assertFalse(response.isAccepted());
    }

    private void assertIsAccepted() {
        assertNotNull(response);
        assertTrue(response.isAccepted());
    }
}
