package com.salesianostriana.dam.eventify.repository;

import com.salesianostriana.dam.eventify.model.Evento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EventoRepository extends JpaRepository <Evento, Long> {

}
