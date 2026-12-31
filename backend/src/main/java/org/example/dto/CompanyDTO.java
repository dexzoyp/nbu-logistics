package org.example.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Column;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.example.data.entity.CompanyPartner;
import org.example.data.entity.Office;

import java.util.HashSet;
import java.util.Set;


@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class CompanyDTO {

    private long id;

    @NotBlank
    private String name;

    private String address;

    private String email;

    private Set<Office> offices = new HashSet<>(); // check

    private Set<CompanyPartnerDTO> partners = new HashSet<>(); // check

}
