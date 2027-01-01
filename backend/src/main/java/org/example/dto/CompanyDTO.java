package org.example.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;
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

    private Set<OfficeDTO> offices = new HashSet<>(); // check

    private Set<CompanyPartnerDTO> partners = new HashSet<>(); // check

}
