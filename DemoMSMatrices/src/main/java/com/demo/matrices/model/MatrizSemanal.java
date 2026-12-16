package com.demo.matrices.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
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
@Schema(description = "Matriz de casos de dengue por semana epidemiológica")
public class MatrizSemanal {

    @Id
    @Schema(accessMode = Schema.AccessMode.READ_ONLY, example = "6b22c53209cde8c835ea7680")
    private String id;

    @NotBlank(message = "El departamento es obligatorio")
    @Size(max = 60, message = "El departamento no puede superar 60 caracteres")
    @Schema(example = "PIURA")
    private String departamento;

    @NotNull(message = "El año es obligatorio")
    @Min(value = 2000, message = "El año debe ser mayor o igual a 2000")
    @Max(value = 2100, message = "El año debe ser menor o igual a 2100")
    @Schema(example = "2026")
    private Integer anio;

    @NotBlank(message = "El tipo es obligatorio")
    @Pattern(regexp = "CONFIRMADOS|PROBABLES|FALLECIDOS", flags = Pattern.Flag.CASE_INSENSITIVE,
            message = "El tipo debe ser CONFIRMADOS, PROBABLES o FALLECIDOS")
    @Schema(example = "CONFIRMADOS", allowableValues = {"CONFIRMADOS", "PROBABLES", "FALLECIDOS"})
    private String tipo;

    @NotEmpty(message = "casosPorSemana debe tener al menos una semana")
    @Schema(description = "Claves SE1..SE53, valores ≥ 0", example = "{\"SE48\": 30, \"SE49\": 40, \"SE50\": 50}")
    private Map<
            @Pattern(regexp = "SE([1-9]|[1-4][0-9]|5[0-3])", message = "Las semanas deben tener formato SE1..SE53") String,
            @NotNull(message = "Cada semana debe tener un valor")
            @PositiveOrZero(message = "Los casos por semana no pueden ser negativos") Integer> casosPorSemana;

    @Schema(accessMode = Schema.AccessMode.READ_ONLY, description = "Suma calculada de casosPorSemana", example = "120")
    private Integer total;
}
