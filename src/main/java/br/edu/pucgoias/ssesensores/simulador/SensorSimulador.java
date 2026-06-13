package br.edu.pucgoias.ssesensores.simulador;

import java.io.IOException;
import java.util.Random;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import br.edu.pucgoias.ssesensores.model.LeituraTemperatura;
import br.edu.pucgoias.ssesensores.service.EventoService;

@Component
public class SensorSimulador {

    private final EventoService eventoService;
    private final Random random = new Random();

    private final String[] sensores = {"sala", "server", "externo"};

    public SensorSimulador(EventoService eventoService) {
        this.eventoService = eventoService;
    }

    @Scheduled(fixedRate = 2000)
    public void emitirLeituras() throws IOException {
        for (String sensor : sensores) {
            double valor = 20.0 + random.nextDouble() * 10;

            LeituraTemperatura leitura = new LeituraTemperatura(
                    sensor,
                    valor,
                    System.currentTimeMillis()
            );

            eventoService.publicar("temperatura", leitura);
        }
    }
}