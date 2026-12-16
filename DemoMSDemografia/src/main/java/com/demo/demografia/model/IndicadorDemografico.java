package com.demo.demografia.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "indicadores_demograficos")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Indicador de dengue por DIRIS/GERESA/DIRESA, curso de vida y sexo")
public class IndicadorDemografico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(accessMode = Schema.AccessMode.READ_ONLY, example = "1")
    private Long id;

    @NotBlank(message = "La DIRIS/GERESA/DIRESA es obligatoria")
    @Size(max = 80, message = "La DIRIS/GERESA/DIRESA no puede superar 80 caracteres")
    @Schema(example = "DIRESA PIURA")
    private String dirisGeresaDiresa;

    @NotBlank(message = "El curso de vida es obligatorio")
    @Pattern(regexp = "NI[ÑN]O|ADOLESCENTE|JOVEN|ADULTO|ADULTO MAYOR", flags = Pattern.Flag.CASE_INSENSITIVE,
            message = "El curso de vida debe ser NIÑO, ADOLESCENTE, JOVEN, ADULTO o ADULTO MAYOR")
    @Schema(example = "ADULTO", allowableValues = {"NIÑO", "ADOLESCENTE", "JOVEN", "ADULTO", "ADULTO MAYOR"})
    private String cursoVida;

    @NotBlank(message = "El sexo es obligatorio")
    @Pattern(regexp = "M|F", flags = Pattern.Flag.CASE_INSENSITIVE, message = "El sexo debe ser M o F")
    @Schema(example = "F", allowableValues = {"M", "F"})
    private String sexo;

    @NotNull(message = "Los casos confirmados son obligatorios")
    @PositiveOrZero(message = "Los casos confirmados no pueden ser negativos")
    @Schema(example = "60")
    private Integer confirmados;

    @NotNull(message = "Los casos probables son obligatorios")
    @PositiveOrZero(message = "Los casos probables no pueden ser negativos")
    @Schema(example = "20")
    private Integer probables;

    @NotNull(message = "Los fallecidos son obligatorios")
    @PositiveOrZero(message = "Los fallecidos no pueden ser negativos")
    @Schema(example = "1")
    private Integer fallecidos;

    @PositiveOrZero(message = "La tasa de incidencia no puede ser negativa")
    @Schema(description = "Casos por 100 000 habitantes", example = "35.4")
    private Double tasaIncidencia;

    @DecimalMin(value = "0.0", message = "La letalidad debe estar entre 0 y 100")
    @DecimalMax(value = "100.0", message = "La letalidad debe estar entre 0 y 100")
    @Schema(description = "Porcentaje de fallecidos sobre casos", example = "1.25")
    private Double letalidad;
}
