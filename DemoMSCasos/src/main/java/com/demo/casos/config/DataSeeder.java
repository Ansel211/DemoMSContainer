package com.demo.casos.config;

import com.demo.casos.model.CasoDengue;
import com.demo.casos.repository.CasoDengueRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * Datos de prueba FICTICIOS para la demo. Solo se insertan si la tabla está vacía.
 * Se desactiva con app.seed.enabled=false.
 */
@Component
@ConditionalOnProperty(name = "app.seed.enabled", havingValue = "true", matchIfMissing = true)
public class DataSeeder implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataSeeder.class);

    private static final String[] DEPARTAMENTOS = {
            "PIURA", "LIMA", "LAMBAYEQUE", "LA LIBERTAD", "TUMBES", "LORETO", "SAN MARTIN", "ICA"
    };
    private static final int[] BASE = {140, 95, 80, 60, 45, 70, 50, 30};

    private final CasoDengueRepository repository;

    public DataSeeder(CasoDengueRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }
        List<CasoDengue> datos = new ArrayList<>();
        for (int d = 0; d < DEPARTAMENTOS.length; d++) {
            for (int se = 47; se <= 50; se++) {
                int confirmados = BASE[d] + (se - 47) * (d + 3);
                int probables = confirmados / 3;
                datos.add(new CasoDengue(null, DEPARTAMENTOS[d], 2026, se,
                        confirmados, probables,
                        (int) (confirmados * 0.7),
                        Math.max(0, confirmados / 60),
                        Math.max(0, confirmados / 90),
                        String.format("2026-12-%02d", se - 35)));
            }
        }
        repository.saveAll(datos);
        log.info("Datos semilla: {} registros de casos insertados", datos.size());
    }
}
