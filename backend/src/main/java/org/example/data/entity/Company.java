package org.example.data.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.util.Set;
import java.util.HashSet;

@Entity
@Table(name = "company")
@Getter
@Setter
public class Company extends BaseEntity {

    @Column(name = "name", nullable = false)
    @JsonProperty("company_name")
    private String name;

    @Column(name = "address")
    @JsonProperty("company_address")
    private String address;

    @Column(name = "email")
    @JsonProperty("company_email")
    private String email;

    @OneToMany(mappedBy = "company")
    private Set<Office> offices = new HashSet<>(); // check

    @OneToMany(mappedBy = "company")
    private Set<CompanyPartner> partners = new HashSet<>(); // check

}
