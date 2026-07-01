package com.example.Tienda_ropa.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Tienda_ropa.model.Prenda;

// @Repository define que esta interfaz maneja el acceso seguro a los datos
@Repository
public interface PrendaRepository extends JpaRepository<Prenda, Long> {
    // Aquí ya tenemos heredados los métodos para guardar y consultar en la DB
}
