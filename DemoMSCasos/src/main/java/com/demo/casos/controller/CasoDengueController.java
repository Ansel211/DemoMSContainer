package com.demo.casos.controller;

import com.demo.casos.model.CasoDengue;
import com.demo.casos.service.CasoDengueService;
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
@RequestMapping("/api/casos")
@Tag(name = "Casos de dengue", description = "Casos por departamento y semana epidemiológica (PostgreSQL)")
public class CasoDengueController {

    private final CasoDengueService service;

    public CasoDengueController(CasoDengueService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Listar casos", description = "Sin filtro o con departamento=NACIONAL devuelve todos los registros")
    public List<CasoDengue> listar(
            @Parameter(description = "Departamento, p. ej. PIURA") @RequestParam(required = false) String departamento) {
        return service.listar(departamento);
    }

    @GetMapping("/resumen")
    @Operation(summary = "Resumen de la sala situacional",
            description = "Totales de casos, confirmados, probables, recuperados, gestantes y fallecidos")
    public Map<String, Object> resumen(
            @Parameter(description = "Departamento; vacío o NACIONAL = todo el país") @RequestParam(required = false) String departamento) {
        return service.resumen(departamento);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener un caso por id")
    @ApiResponse(responseCode = "404", description = "No existe el caso")
    public CasoDengue obtenerPorId(@PathVariable Long id) {
        return service.obtenerPorId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Registrar un caso")
    @ApiResponse(responseCode = "400", description = "Datos inválidos")
    public CasoDengue crear(@Valid @RequestBody CasoDengue caso) {
        return service.crear(caso);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar un caso")
    @ApiResponse(responseCode = "400", description = "Datos inválidos")
    @ApiResponse(responseCode = "404", description = "No existe el caso")
    public CasoDengue actualizar(@PathVariable Long id, @Valid @RequestBody CasoDengue caso) {
        return service.actualizar(id, caso);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Eliminar un caso")
    @ApiResponse(responseCode = "404", description = "No existe el caso")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}
