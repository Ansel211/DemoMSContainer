package com.demo.demografia.controller;

import com.demo.demografia.model.IndicadorDemografico;
import com.demo.demografia.service.IndicadorDemograficoService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/demografia")
@CrossOrigin(origins = "*")
public class IndicadorDemograficoController {

    private final IndicadorDemograficoService service;

    public IndicadorDemograficoController(IndicadorDemograficoService service) {
        this.service = service;
    }

    @GetMapping
    public List<IndicadorDemografico> listar(@RequestParam(required = false) String diris) {
        return service.listar(diris);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public IndicadorDemografico crear(@RequestBody IndicadorDemografico indicador) {
        return service.crear(indicador);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}