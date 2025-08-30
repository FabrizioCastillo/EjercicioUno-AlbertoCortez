package org.example;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = "residente")


class Domicilio {
    private String calle;
    private int numero;
    private Persona residente;
}