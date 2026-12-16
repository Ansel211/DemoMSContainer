package com.demo.matrices.controller;

import com.demo.matrices.model.MatrizSemanal;
import com.demo.matrices.service.MatrizSemanalService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

// CORS se gestiona de forma centralizada en DemoMSGateway
@RestController
@RequestMapping("/api/matrices")
@Tag(name = "Matrices semanales", description = "Casos por semana epidemiológica (MongoDB) y consolidado con DemoMSCasos")
public class MatrizSemanalController {

    private final MatrizSemanalService service;

    public MatrizSemanalController(MatrizSemanalService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Listar matrices", description = "Sin filtro o con departamento=NACIONAL devuelve todas")
    public List<MatrizSemanal> listar(
            @Parameter(description = "Departamento, p. ej. PIURA") @RequestParam(required = false) String departamento) {
        return service.listar(departamento);
    }

    @GetMapping("/consolidado-casos")
    @Operation(summary = "Consolidado con DemoMSCasos",
            description = "Número de matrices registradas + resumen obtenido de DemoMSCasos vía OpenFeign/Eureka")
    @ApiResponse(responseCode = "503", description = "DemoMSCasos no disponible")
    public Map<String, Object> consolidadoCasos(
            @Parameter(description = "Departamento; vacío o NACIONAL = todo el país") @RequestParam(required = false) String departamento) {
        return service.consolidadoCasos(departamento);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener una matriz por id")
    @ApiResponse(responseCode = "404", description = "No existe la matriz")
    public MatrizSemanal obtenerPorId(@PathVariable String id) {
        return service.obtenerPorId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Registrar una matriz", description = "El total se calcula a partir de casosPorSemana")
    @ApiResponse(responseCode = "400", description = "Datos inválidos")
    public MatrizSemanal crear(@Valid @RequestBody MatrizSemanal matriz) {
        return service.crear(matriz);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar una matriz", description = "El total se recalcula a partir de casosPorSemana")
    @ApiResponse(responseCode = "400", description = "Datos inválidos")
    @ApiResponse(responseCode = "404", description = "No existe la matriz")
    public MatrizSemanal actualizar(@PathVariable String id, @Valid @RequestBody MatrizSemanal matriz) {
        return service.actualizar(id, matriz);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Eliminar una matriz")
    @ApiResponse(responseCode = "404", description = "No existe la matriz")
    public void eliminar(@PathVariable String id) {
        service.eliminar(id);
    }
}
