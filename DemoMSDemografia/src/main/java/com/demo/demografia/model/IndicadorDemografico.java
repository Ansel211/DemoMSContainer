package com.demo.demografia.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "indicadores_demograficos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class IndicadorDemografico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String dirisGeresaDiresa;
    private String cursoVida;
    private String sexo;
    private Integer confirmados;
    private Integer probables;
    private Integer fallecidos;
    private Double tasaIncidencia;
    private Double letalidad;
}