package com.demo.matrices.controller;

import com.demo.matrices.model.MatrizSemanal;
import com.demo.matrices.service.MatrizSemanalService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/matrices")
@CrossOrigin(origins = "*")
public class MatrizSemanalController {

    private final MatrizSemanalService service;

    public MatrizSemanalController(MatrizSemanalService service) {
        this.service = service;
    }

    @GetMapping
    public List<MatrizSemanal> listar(@RequestParam(required = false) String departamento) {
        return service.listar(departamento);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MatrizSemanal crear(@RequestBody MatrizSemanal matriz) {
        return service.crear(matriz);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable String id) {
        service.eliminar(id);
    }

    @GetMapping("/consolidado-casos")
    public Map<String, Object> consolidadoCasos(@RequestParam(required = false) String departamento) {
        return service.consolidadoCasos(departamento);
    }
}