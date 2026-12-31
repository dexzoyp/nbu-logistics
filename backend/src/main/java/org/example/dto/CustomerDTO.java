package org.example.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;


@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class CustomerDTO {

    @JsonProperty("customer_id")
    private long id;

    private String firstName;

    private String lastName;

    private String email;

    //private LocalDate registrationDate;


}
