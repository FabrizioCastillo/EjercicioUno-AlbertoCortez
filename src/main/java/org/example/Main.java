package org.example;
import lombok.*;
@Builder
@Data
public class Main {
    public static void main(String[] args) {

        Domicilio Casa = Domicilio.builder()
                .calle("Calle falsa")
                .numero(123)
                .build();

        Persona yo = Persona.builder()
                .nombre("Juan")
                .edad(30)
                .domicilio(Casa)
                .build();

        Casa.setResidente(yo);

        System.out.println(yo);
    }
}