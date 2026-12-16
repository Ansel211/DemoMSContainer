package com.demo.matrices.repository;

import com.demo.matrices.model.MatrizSemanal;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface MatrizSemanalRepository extends MongoRepository<MatrizSemanal, String> {
    List<MatrizSemanal> findByDepartamentoIgnoreCase(String departamento);
}