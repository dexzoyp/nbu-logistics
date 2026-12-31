package org.example.data.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "company_partner")
@Getter
@Setter
public class CompanyPartner extends BaseEntity {

    @Column(name = "name", nullable = false)
    //@JsonProperty("name")
    private String name;

    @Column(name = "email")
    //@JsonProperty("company_name")
    private String email;

    @Column(name = "phone")
    //@JsonProperty("company_name")
    private String phone;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "company_id", nullable = false)
    private Company company;

}
