package com.demo.demografia.service;

import com.demo.demografia.exception.RecursoNoEncontradoException;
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
            return repository.findByDirisGeresaDiresaContainingIgnoreCase(diris.trim());
        }
        return repository.findAll();
    }

    public IndicadorDemografico obtenerPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el indicador demográfico con id " + id));
    }

    public IndicadorDemografico crear(IndicadorDemografico indicador) {
        indicador.setId(null);
        return repository.save(normalizar(indicador));
    }

    public IndicadorDemografico actualizar(Long id, IndicadorDemografico indicador) {
        obtenerPorId(id);
        indicador.setId(id);
        return repository.save(normalizar(indicador));
    }

    public void eliminar(Long id) {
        if (!repository.existsById(id)) {
            throw new RecursoNoEncontradoException("No existe el indicador demográfico con id " + id);
        }
        repository.deleteById(id);
    }

    private IndicadorDemografico normalizar(IndicadorDemografico i) {
        i.setCursoVida(i.getCursoVida().trim().toUpperCase().replace("NINO", "NIÑO"));
        i.setSexo(i.getSexo().trim().toUpperCase());
        return i;
    }
}
