package org.example.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.data.entity.enums.LocationType;
import org.example.data.entity.enums.ParcelStatus;

import java.math.BigDecimal;
import java.time.LocalDate;


@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ParcelResponseDTO {

    private String sender;

    private String recipient;

    private String registeredBy;

    private BigDecimal weight;

    private BigDecimal price;

    private LocationType pickupType;

    private LocationType deliveryType;

    private String pickupAddress;

    private String deliveryAddress;

    private LocalDate registrationDate;

    private ParcelStatus status;
}