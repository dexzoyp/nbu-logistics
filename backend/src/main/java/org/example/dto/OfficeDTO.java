package org.example.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.time.LocalDate;


@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class OfficeDTO {

    @JsonProperty("office_id")
    private long id;

    private String name;

    private String address;

    private String email;

    private String phone;

    private LocalDate registrationDate;

}
