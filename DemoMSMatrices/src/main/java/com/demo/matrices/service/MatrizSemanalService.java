package com.demo.matrices.service;

import com.demo.matrices.client.CasosClient;
import com.demo.matrices.exception.RecursoNoEncontradoException;
import com.demo.matrices.model.MatrizSemanal;
import com.demo.matrices.repository.MatrizSemanalRepository;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class MatrizSemanalService {

    private final MatrizSemanalRepository repository;
    private final CasosClient casosClient;

    public MatrizSemanalService(MatrizSemanalRepository repository, CasosClient casosClient) {
        this.repository = repository;
        this.casosClient = casosClient;
    }

    public List<MatrizSemanal> listar(String departamento) {
        if (departamento != null && !departamento.isBlank() && !departamento.trim().equalsIgnoreCase("NACIONAL")) {
            return repository.findByDepartamentoIgnoreCase(departamento.trim());
        }
        return repository.findAll();
    }

    public MatrizSemanal obtenerPorId(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe la matriz semanal con id " + id));
    }

    public MatrizSemanal crear(MatrizSemanal matriz) {
        matriz.setId(null);
        return repository.save(normalizar(matriz));
    }

    public MatrizSemanal actualizar(String id, MatrizSemanal matriz) {
        obtenerPorId(id);
        matriz.setId(id);
        return repository.save(normalizar(matriz));
    }

    public void eliminar(String id) {
        if (!repository.existsById(id)) {
            throw new RecursoNoEncontradoException("No existe la matriz semanal con id " + id);
        }
        repository.deleteById(id);
    }

    public Map<String, Object> consolidadoCasos(String departamento) {
        Map<String, Object> resp = new LinkedHashMap<>();
        resp.put("matricesRegistradas", listar(departamento).size());
        resp.put("resumenDesdeDemoMSCasos", casosClient.obtenerResumenCasos(departamento));
        return resp;
    }

    /** El total siempre se calcula a partir de casosPorSemana para que no quede inconsistente. */
    private MatrizSemanal normalizar(MatrizSemanal matriz) {
        matriz.setTipo(matriz.getTipo().trim().toUpperCase());
        matriz.setTotal(matriz.getCasosPorSemana().values().stream()
                .mapToInt(v -> v == null ? 0 : v)
                .sum());
        return matriz;
    }
}
