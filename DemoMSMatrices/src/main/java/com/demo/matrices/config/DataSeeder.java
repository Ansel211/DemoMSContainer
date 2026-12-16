package com.demo.matrices.config;

import com.demo.matrices.model.MatrizSemanal;
import com.demo.matrices.repository.MatrizSemanalRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Datos de prueba FICTICIOS para la demo. Solo se insertan si la colección está vacía.
 * Se desactiva con app.seed.enabled=false.
 */
@Component
@ConditionalOnProperty(name = "app.seed.enabled", havingValue = "true", matchIfMissing = true)
public class DataSeeder implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataSeeder.class);

    private static final String[] DEPARTAMENTOS = {"PIURA", "LIMA", "LAMBAYEQUE", "LA LIBERTAD", "TUMBES", "LORETO"};
    private static final int[] BASE = {90, 70, 55, 40, 30, 50};

    private final MatrizSemanalRepository repository;

    public DataSeeder(MatrizSemanalRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }
        List<MatrizSemanal> datos = new ArrayList<>();
        for (int d = 0; d < DEPARTAMENTOS.length; d++) {
            datos.add(matriz(DEPARTAMENTOS[d], "CONFIRMADOS", BASE[d], d + 2));
            datos.add(matriz(DEPARTAMENTOS[d], "PROBABLES", BASE[d] / 3, 1));
        }
        repository.saveAll(datos);
        log.info("Datos semilla: {} matrices semanales insertadas", datos.size());
    }

    private MatrizSemanal matriz(String departamento, String tipo, int base, int crecimiento) {
        Map<String, Integer> semanas = new LinkedHashMap<>();
        int total = 0;
        for (int se = 41; se <= 50; se++) {
            int valor = base + (se - 41) * crecimiento;
            semanas.put("SE" + se, valor);
            total += valor;
        }
        return new MatrizSemanal(null, departamento, 2026, tipo, semanas, total);
    }
}
