package com.api.school_management.Dto;

import jakarta.validation.constraints.*;
import lombok.*;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentRequest {

    @NotBlank(message = "El nombre no puede estar vacio")
    private String firstName;

    @NotBlank(message = "El apellido no puede estar vacio")
    private String lastName;

    @Email(message = "El email debe de tener un formato valido")
    @NotBlank(message = "El email no puede estar vacio")
    private String email;

    @Min(value = 5, message = "la edad minima es 5 años")
    @Max(value = 12, message = "la edad maxima es 12 años")
    private int age;

    @NotBlank(message = "El grado no puede estar vacio")
    private String grade;
}
