package com.demo.matrices.service;

import com.demo.matrices.client.CasosClient;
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
        if (departamento != null && !departamento.isBlank() && !departamento.equalsIgnoreCase("NACIONAL")) {
            return repository.findByDepartamentoIgnoreCase(departamento);
        }
        return repository.findAll();
    }

    public MatrizSemanal crear(MatrizSemanal matriz) {
        if (matriz.getTotal() == null && matriz.getCasosPorSemana() != null) {
            int suma = matriz.getCasosPorSemana().values().stream()
                    .mapToInt(v -> v == null ? 0 : v)
                    .sum();
            matriz.setTotal(suma);
        }
        return repository.save(matriz);
    }

    public void eliminar(String id) {
        repository.deleteById(id);
    }

    public Map<String, Object> consolidadoCasos(String departamento) {
        Map<String, Object> resp = new LinkedHashMap<>();
        resp.put("matricesRegistradas", listar(departamento).size());
        resp.put("resumenDesdeDemoMSCasos", casosClient.obtenerResumenCasos(departamento));
        return resp;
    }
}