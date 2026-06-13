package br.edu.pucgoias.ssesensores.controller;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import br.edu.pucgoias.ssesensores.service.EventoService;

@RestController
@CrossOrigin(origins = "*")
public class SensorController {

    private final EventoService eventoService;

    public SensorController(EventoService eventoService) {
        this.eventoService = eventoService;
    }

    @GetMapping(value = "/sensores/stream",
            produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public SseEmitter stream(
            @RequestHeader(value = "Last-Event-ID", required = false)
            String lastId) {

        SseEmitter emitter = new SseEmitter(-1L);

        eventoService.registrar(emitter);

        emitter.onCompletion(() -> eventoService.remover(emitter));
        emitter.onTimeout(() -> eventoService.remover(emitter));
        emitter.onError((e) -> eventoService.remover(emitter));

        return emitter;
    }
}