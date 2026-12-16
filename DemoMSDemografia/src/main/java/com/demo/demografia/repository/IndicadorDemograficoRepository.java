package com.demo.demografia.repository;

import com.demo.demografia.model.IndicadorDemografico;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IndicadorDemograficoRepository extends JpaRepository<IndicadorDemografico, Long> {
    List<IndicadorDemografico> findByDirisGeresaDiresaContainingIgnoreCase(String filtro);
}