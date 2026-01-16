package com.salesianostriana.dam.eventify.service;

import com.salesianostriana.dam.eventify.dto.CreateEntradaRequest;
import com.salesianostriana.dam.eventify.model.Asistente;
import com.salesianostriana.dam.eventify.model.Entrada;
import com.salesianostriana.dam.eventify.model.Estado;
import com.salesianostriana.dam.eventify.model.Evento;
import com.salesianostriana.dam.eventify.repository.EntradaRepository;
import com.salesianostriana.dam.eventify.repository.EventoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class EntradaService {

    private final EntradaRepository repository;
    private final EventoRepository eventoRepository;

    Evento evento = new Evento();
    Asistente asisitente = new Asistente();

    public void comprarEntrada (CreateEntradaRequest request) {
        if (repository.findAll().size() < evento.getAforoMaximo()) {
            throw new RuntimeException("Error, ya se ha completado el aforo");
        }

        Long evento_id = evento.getId();
        Long asistente_id = asisitente.getId();

        Entrada entrada = new Entrada();
        entrada.setFechaCompra(LocalDate.now());
        entrada.setEstado(Estado.ACTIVA);
        entrada.setEvento(request.evento_id);
        entrada.setAsistente(request.asistente_id);

        repository.save(entrada);

    }

    public void cancelarEntrada(Long entrada_id) {

        Entrada entrada = repository.findById(entrada_id).orElseThrow();

        entrada.setEstado(Estado.CANCELADA);

        repository.delete(entrada);

    }

}
