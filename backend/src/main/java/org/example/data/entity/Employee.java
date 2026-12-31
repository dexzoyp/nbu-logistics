package org.example.data.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.example.data.entity.enums.*;
import java.util.Set;
import java.util.HashSet;

@Entity
@Table(name = "employee")
@Getter
@Setter
public class Employee extends UserEntity {

    @Enumerated(EnumType.STRING)
    @Column(name = "employee_role", nullable = false)
    private EmployeeRole employeeRole;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "office_id", nullable = false)
    private Office office;

    @OneToMany(mappedBy = "registeredBy")
    private Set<Parcel> registeredParcels = new HashSet<>();

}
