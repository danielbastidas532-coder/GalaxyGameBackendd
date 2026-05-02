package com.TiendaVideojuegos.GalaxyGame.Repositorio;

import com.TiendaVideojuegos.GalaxyGame.Modelo.MColeccionJuego;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IColeccionJuego extends JpaRepository<MColeccionJuego,String>{

        List<MColeccionJuego> findByNomColeccionJuego (String nombrecoleccion);

}
