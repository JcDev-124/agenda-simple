package com.agenda.customer;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "customers")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Customer {

    @Id
    @Column(nullable = false, unique = true)
    @NotBlank(message = "Document is mandatory")
    private String document; // agora é a primary key

    private LocalDate dateBirth;
    private String phoneNumber;
    private String email;
}
