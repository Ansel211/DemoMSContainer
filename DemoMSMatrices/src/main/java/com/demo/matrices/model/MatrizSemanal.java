package com.demo.matrices.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Map;

@Document(collection = "matrices_semanales")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MatrizSemanal {

    @Id
    private String id;

    private String departamento;
    private Integer anio;
    private String tipo;
    private Map<String, Integer> casosPorSemana;
    private Integer total;
}