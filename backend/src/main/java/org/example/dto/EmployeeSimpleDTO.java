package org.example.dto;

import lombok.*;
import org.example.data.entity.enums.EmployeeRole;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class EmployeeSimpleDTO {

    private String firstName;

    private String lastName;

    private EmployeeRole employeeRole;
}
