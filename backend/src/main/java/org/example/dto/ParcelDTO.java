package org.example.dto;

import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import org.example.data.entity.enums.LocationType;
import org.example.data.entity.enums.ParcelStatus;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.time.LocalDate;


@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class ParcelDTO {

    @JsonProperty("parcel_id")
    private long id;
    //@Enumerated(EnumType.STRING)
    //@Column(name = "pickup_type", nullable = false)
    private LocationType pickupType;

    //@Enumerated(EnumType.STRING)
    //@Column(name = "delivery_type", nullable = false)
    private LocationType deliveryType;

    //@Column(name = "pickup_address", nullable = false)
    //private String pickupAddress;

    //@Column(name = "delivery_address", nullable = false)
    //private String deliveryAddress;

    //@Column(name = "weight", precision = 10, scale = 3, nullable = false)
    //private BigDecimal weight;

    //@Column(name = "price", precision = 10, scale = 2, nullable = false)
    //private BigDecimal price;

    //@Column(name = "registered_at", nullable = false)
    private LocalDate registrationDate;

    //@Enumerated(EnumType.STRING)
    //@Column(name = "status", nullable = false)
    private ParcelStatus status;
}
