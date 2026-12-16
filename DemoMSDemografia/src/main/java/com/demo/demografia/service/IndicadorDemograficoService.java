package com.demo.demografia.service;

import com.demo.demografia.model.IndicadorDemografico;
import com.demo.demografia.repository.IndicadorDemograficoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IndicadorDemograficoService {

    private final IndicadorDemograficoRepository repository;

    public IndicadorDemograficoService(IndicadorDemograficoRepository repository) {
        this.repository = repository;
    }

    public List<IndicadorDemografico> listar(String diris) {
        if (diris != null && !diris.isBlank()) {
            return repository.findByDirisGeresaDiresaContainingIgnoreCase(diris);
        }
        return repository.findAll();
    }

    public IndicadorDemografico crear(IndicadorDemografico indicador) {
        return repository.save(indicador);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}