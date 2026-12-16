package com.demo.casos.controller;

import com.demo.casos.model.CasoDengue;
import com.demo.casos.service.CasoDengueService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/casos")
@CrossOrigin(origins = "*")
public class CasoDengueController {

    private final CasoDengueService service;

    public CasoDengueController(CasoDengueService service) {
        this.service = service;
    }

    @GetMapping
    public List<CasoDengue> listar(@RequestParam(required = false) String departamento) {
        return service.listar(departamento);
    }

    @GetMapping("/{id}")
    public CasoDengue obtenerPorId(@PathVariable Long id) {
        return service.obtenerPorId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CasoDengue crear(@RequestBody CasoDengue caso) {
        return service.crear(caso);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }

    @GetMapping("/resumen")
    public Map<String, Object> resumen(@RequestParam(required = false) String departamento) {
        return service.resumen(departamento);
    }
}