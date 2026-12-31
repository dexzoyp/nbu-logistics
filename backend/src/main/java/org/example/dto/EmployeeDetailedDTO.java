package org.example.dto;

import lombok.*;
import org.example.data.entity.enums.EmployeeRole;
import org.example.data.entity.enums.Gender;

import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class EmployeeDetailedDTO {

    private String firstName;

    private String lastName;

    private Gender gender;

    private EmployeeRole employeeRole;

    private String username;

    private String password;

    private String email;

    private long office;

    private LocalDate registrationDate;


}
