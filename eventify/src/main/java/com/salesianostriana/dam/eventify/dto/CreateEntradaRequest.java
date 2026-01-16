package com.salesianostriana.dam.eventify.dto;

import com.salesianostriana.dam.eventify.model.Estado;

import java.time.LocalDate;

public record CreateEntradaRequest(
        Estado estado,
        LocalDate fechaCompra,
        Long evento_id,
        Long asistente_id
) {

}
