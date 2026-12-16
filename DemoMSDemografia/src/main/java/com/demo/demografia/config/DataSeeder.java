package com.demo.demografia.config;

import com.demo.demografia.model.IndicadorDemografico;
import com.demo.demografia.repository.IndicadorDemograficoRepository;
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

    private static final String[] DIRIS = {
            "DIRESA PIURA", "DIRIS LIMA CENTRO", "DIRIS LIMA NORTE", "GERESA LAMBAYEQUE", "DIRESA TUMBES", "DIRESA LORETO"
    };
    private static final String[] CURSOS = {"NIÑO", "ADOLESCENTE", "JOVEN", "ADULTO", "ADULTO MAYOR"};
    private static final int[] PESO_CURSO = {14, 10, 18, 26, 9};

    private final IndicadorDemograficoRepository repository;

    public DataSeeder(IndicadorDemograficoRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }
        List<IndicadorDemografico> datos = new ArrayList<>();
        for (int d = 0; d < DIRIS.length; d++) {
            for (int c = 0; c < CURSOS.length; c++) {
                for (String sexo : new String[]{"F", "M"}) {
                    int confirmados = PESO_CURSO[c] * (6 - d) / 2 + (sexo.equals("F") ? 3 : 0);
                    int probables = confirmados / 3;
                    int fallecidos = CURSOS[c].equals("ADULTO MAYOR") ? Math.max(1, confirmados / 25) : confirmados / 60;
                    double letalidad = confirmados == 0 ? 0 : Math.round(fallecidos * 10000.0 / confirmados) / 100.0;
                    double tasa = Math.round(confirmados * 1.7 * 10) / 10.0;
                    datos.add(new IndicadorDemografico(null, DIRIS[d], CURSOS[c], sexo,
                            confirmados, probables, fallecidos, tasa, letalidad));
                }
            }
        }
        repository.saveAll(datos);
        log.info("Datos semilla: {} indicadores demográficos insertados", datos.size());
    }
}
