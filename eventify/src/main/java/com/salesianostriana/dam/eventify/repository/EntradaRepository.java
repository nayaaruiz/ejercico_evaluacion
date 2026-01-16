package com.salesianostriana.dam.eventify.repository;

import com.salesianostriana.dam.eventify.model.Entrada;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EntradaRepository extends JpaRepository <Entrada, Long> {

    List<Entrada> findAll();

    Optional<Entrada> findById(Long entrada_id);
}
