package com.demo.casos.repository;

import com.demo.casos.model.CasoDengue;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CasoDengueRepository extends JpaRepository<CasoDengue, Long> {
    List<CasoDengue> findByDepartamentoIgnoreCase(String departamento);
}