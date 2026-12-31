package org.example.data.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.util.Set;
import java.util.HashSet;

@Entity
@Table(name = "customer")
@Getter
@Setter
public class Customer extends UserEntity {

    @OneToMany(mappedBy = "sender")
    private Set<Parcel> sentParcels = new HashSet<>();

    @OneToMany(mappedBy = "recipient")
    private Set<Parcel> incomingParcels = new HashSet<>();

}
