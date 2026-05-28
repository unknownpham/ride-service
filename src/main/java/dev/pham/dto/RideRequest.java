package dev.pham.dto;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType
public class RideRequest {
    @XmlElement(required = true)
    private RideInfo ride;

    public RideInfo getRide() {
        return ride;
    }

    public void setRide(RideInfo ride) {
        this.ride = ride;
    }
}
