package com.salesianostriana.dam.eventify.repository;

import com.salesianostriana.dam.eventify.model.Asistente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AsistenteRepository extends JpaRepository <Asistente, Long> {
}
