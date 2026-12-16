package com.demo.casos.service;

import com.demo.casos.exception.RecursoNoEncontradoException;
import com.demo.casos.model.CasoDengue;
import com.demo.casos.repository.CasoDengueRepository;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class CasoDengueService {

    private final CasoDengueRepository repository;

    public CasoDengueService(CasoDengueRepository repository) {
        this.repository = repository;
    }

    public List<CasoDengue> listar(String departamento) {
        if (esDepartamento(departamento)) {
            return repository.findByDepartamentoIgnoreCase(departamento.trim());
        }
        return repository.findAll();
    }

    public CasoDengue obtenerPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el caso de dengue con id " + id));
    }

    public CasoDengue crear(CasoDengue caso) {
        caso.setId(null);
        return repository.save(caso);
    }

    public CasoDengue actualizar(Long id, CasoDengue caso) {
        obtenerPorId(id);
        caso.setId(id);
        return repository.save(caso);
    }

    public void eliminar(Long id) {
        if (!repository.existsById(id)) {
            throw new RecursoNoEncontradoException("No existe el caso de dengue con id " + id);
        }
        repository.deleteById(id);
    }

    public Map<String, Object> resumen(String departamento) {
        List<CasoDengue> registros = listar(departamento);

        int confirmados = registros.stream().mapToInt(c -> safe(c.getConfirmados())).sum();
        int probables = registros.stream().mapToInt(c -> safe(c.getProbables())).sum();
        int recuperados = registros.stream().mapToInt(c -> safe(c.getRecuperados())).sum();
        int gestantes = registros.stream().mapToInt(c -> safe(c.getGestantes())).sum();
        int fallecidos = registros.stream().mapToInt(c -> safe(c.getFallecidos())).sum();

        Map<String, Object> resp = new LinkedHashMap<>();
        resp.put("ambito", esDepartamento(departamento) ? departamento.trim().toUpperCase() : "NACIONAL");
        resp.put("casosTotales", confirmados + probables);
        resp.put("confirmados", confirmados);
        resp.put("probables", probables);
        resp.put("recuperados", recuperados);
        resp.put("casosGestantes", gestantes);
        resp.put("fallecidos", fallecidos);
        return resp;
    }

    private boolean esDepartamento(String departamento) {
        return departamento != null && !departamento.isBlank() && !departamento.trim().equalsIgnoreCase("NACIONAL");
    }

    private int safe(Integer val) {
        return val == null ? 0 : val;
    }
}
