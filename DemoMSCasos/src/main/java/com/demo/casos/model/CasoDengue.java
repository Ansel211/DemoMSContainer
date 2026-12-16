package com.demo.casos.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "casos_dengue")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CasoDengue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String departamento;
    private Integer anio;
    private Integer semanaEpidemiologica;
    private Integer confirmados;
    private Integer probables;
    private Integer recuperados;
    private Integer gestantes;
    private Integer fallecidos;
    private String fechaCorte;
}