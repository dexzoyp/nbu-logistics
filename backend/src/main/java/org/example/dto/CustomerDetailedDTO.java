package org.example.dto;

import lombok.*;
import org.example.data.entity.enums.Gender;

import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class CustomerDetailedDTO {

    private String firstName;

    private String lastName;

    private Gender gender;

    private String username;

    private String password;

    private String email;

    private LocalDate registrationDate;

}
