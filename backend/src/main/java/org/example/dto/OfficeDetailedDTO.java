package org.example.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.*;
import org.example.data.entity.Company;
import org.example.data.entity.Employee;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;


@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class OfficeDetailedDTO {

    @JsonProperty("office_id")
    private long id;

    private String name;

    private String address;

    private String email;

    private String phone;

    private LocalDate registrationDate;

    //private String company;

    private Set<EmployeeSimpleDTO> employees = new HashSet<>();

}
