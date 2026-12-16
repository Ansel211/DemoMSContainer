package com.demo.matrices.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Map;

@FeignClient(name = "DemoMSCasos")
public interface CasosClient {

    @GetMapping("/api/casos/resumen")
    Map<String, Object> obtenerResumenCasos(@RequestParam(required = false) String departamento);
}