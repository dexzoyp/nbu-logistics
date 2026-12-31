package org.example.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.*;
import org.example.data.entity.enums.EmployeeRole;
import org.example.data.entity.enums.Gender;

import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class EmployeeDTO {

    @JsonProperty("employee_id")
    private long id;

    private String firstName;

    private String lastName;

    //private String username;

    private EmployeeRole employeeRole;

    //private String email;

    //private LocalDate registrationDate;

    @JsonProperty("office_id")
    private Long officeId;

}
