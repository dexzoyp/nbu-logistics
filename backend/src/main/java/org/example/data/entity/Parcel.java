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

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "sender_id", nullable = false)
    private Customer sender;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "recipient_id", nullable = false)
    private Customer recipient;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "registered_by_id", nullable = false)
    private Employee registeredBy;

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

    @Column(name = "registered_at", nullable = false)
    private LocalDate registeredAt;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private ParcelStatus status;

}
