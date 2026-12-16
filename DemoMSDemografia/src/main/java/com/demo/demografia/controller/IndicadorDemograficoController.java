package com.demo.demografia.controller;

import com.demo.demografia.model.IndicadorDemografico;
import com.demo.demografia.service.IndicadorDemograficoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// CORS se gestiona de forma centralizada en DemoMSGateway
@RestController
@RequestMapping("/api/demografia")
@Tag(name = "Indicadores demográficos", description = "Dengue por DIRIS/GERESA/DIRESA, curso de vida y sexo (MySQL)")
public class IndicadorDemograficoController {

    private final IndicadorDemograficoService service;

    public IndicadorDemograficoController(IndicadorDemograficoService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Listar indicadores", description = "Filtro opcional por coincidencia parcial de DIRIS/GERESA/DIRESA")
    public List<IndicadorDemografico> listar(
            @Parameter(description = "Texto a buscar, p. ej. piura") @RequestParam(required = false) String diris) {
        return service.listar(diris);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener un indicador por id")
    @ApiResponse(responseCode = "404", description = "No existe el indicador")
    public IndicadorDemografico obtenerPorId(@PathVariable Long id) {
        return service.obtenerPorId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Registrar un indicador")
    @ApiResponse(responseCode = "400", description = "Datos inválidos")
    public IndicadorDemografico crear(@Valid @RequestBody IndicadorDemografico indicador) {
        return service.crear(indicador);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar un indicador")
    @ApiResponse(responseCode = "400", description = "Datos inválidos")
    @ApiResponse(responseCode = "404", description = "No existe el indicador")
    public IndicadorDemografico actualizar(@PathVariable Long id, @Valid @RequestBody IndicadorDemografico indicador) {
        return service.actualizar(id, indicador);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Eliminar un indicador")
    @ApiResponse(responseCode = "404", description = "No existe el indicador")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}
