package org.example.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;
import org.example.data.entity.enums.LocationType;
import org.example.data.entity.enums.ParcelStatus;

import java.math.BigDecimal;
import java.time.LocalDate;


@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ParcelDetailedDTO {

    @JsonProperty("sender_id")
    private Long senderId;

    @JsonProperty("recipient_id")
    private Long recipientId;

    @JsonProperty("registrator_id")
    private Long registratorId;

    private BigDecimal weight;

    private BigDecimal price;

    private LocationType pickupType;

    private LocationType deliveryType;

    private String pickupAddress;

    private String deliveryAddress;

    private LocalDate registrationDate;

    private ParcelStatus status;
}