package com.demo.casos.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "casos_dengue")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Casos de dengue notificados por departamento y semana epidemiológica")
public class CasoDengue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(accessMode = Schema.AccessMode.READ_ONLY, example = "1")
    private Long id;

    @NotBlank(message = "El departamento es obligatorio")
    @Size(max = 60, message = "El departamento no puede superar 60 caracteres")
    @Schema(example = "PIURA")
    private String departamento;

    @NotNull(message = "El año es obligatorio")
    @Min(value = 2000, message = "El año debe ser mayor o igual a 2000")
    @Max(value = 2100, message = "El año debe ser menor o igual a 2100")
    @Schema(example = "2026")
    private Integer anio;

    @NotNull(message = "La semana epidemiológica es obligatoria")
    @Min(value = 1, message = "La semana epidemiológica debe estar entre 1 y 53")
    @Max(value = 53, message = "La semana epidemiológica debe estar entre 1 y 53")
    @Schema(example = "50")
    private Integer semanaEpidemiologica;

    @NotNull(message = "Los casos confirmados son obligatorios")
    @PositiveOrZero(message = "Los casos confirmados no pueden ser negativos")
    @Schema(example = "120")
    private Integer confirmados;

    @NotNull(message = "Los casos probables son obligatorios")
    @PositiveOrZero(message = "Los casos probables no pueden ser negativos")
    @Schema(example = "45")
    private Integer probables;

    @PositiveOrZero(message = "Los recuperados no pueden ser negativos")
    @Schema(example = "90")
    private Integer recuperados;

    @PositiveOrZero(message = "Los casos en gestantes no pueden ser negativos")
    @Schema(example = "3")
    private Integer gestantes;

    @PositiveOrZero(message = "Los fallecidos no pueden ser negativos")
    @Schema(example = "2")
    private Integer fallecidos;

    @Pattern(regexp = "\\d{4}-\\d{2}-\\d{2}", message = "La fecha de corte debe tener formato yyyy-MM-dd")
    @Schema(example = "2026-12-15")
    private String fechaCorte;
}
