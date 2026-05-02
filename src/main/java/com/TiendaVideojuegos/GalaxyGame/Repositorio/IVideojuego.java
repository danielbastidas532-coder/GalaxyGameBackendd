package com.TiendaVideojuegos.GalaxyGame.Repositorio;

import com.TiendaVideojuegos.GalaxyGame.Modelo.MVideojuego;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.awt.*;
import java.util.List;

@Repository
public interface IVideojuego extends JpaRepository<MVideojuego,String> {
    List<MVideojuego> findByNomVideojuego (String titulo);
}
