package org.example.data.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;
import org.example.data.entity.enums.*;
import java.math.BigDecimal;

@Entity
@Table(name = "parcel")
@Getter
@Setter
public class Parcel extends BaseEntity {

    @Enumerated(EnumType.STRING)
    @Column(name = "pickup_type", nullable = false)
    private LocationType pickupType;

    @Enumerated(EnumType.STRING)
    @Column(name = "delivery_type", nullable = false)
    private LocationType deliveryType;

    @Column(name = "pickup_address", nullable = false)
    private String pickupAddress;

    @Column(name = "delivery_address", nullable = false)
    private String deliveryAddress;

    @Column(name = "weight", precision = 10, scale = 3, nullable = false)
    private BigDecimal weight;

    @Column(name = "price", precision = 10, scale = 2, nullable = false)
    private BigDecimal price;

    @Column(name = "registration_date", nullable = false)
    private LocalDate registrationDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private ParcelStatus status;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "sender_id", nullable = false)
    private Customer sender;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "recipient_id", nullable = false)
    private Customer recipient;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "registrator_id", nullable = false)
    private Employee registeredBy;

}
