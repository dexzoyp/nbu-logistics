package org.example.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;


@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class CompanyPartnerDTO {

    //private long id;

    private long companyId;

    private String name;

    private String phone;

    private String email;

    //private Set<Office> offices = new HashSet<>(); // check

    //private Set<CompanyPartner> partners = new HashSet<>(); // check

}