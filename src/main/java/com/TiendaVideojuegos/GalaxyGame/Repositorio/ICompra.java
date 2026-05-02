package com.TiendaVideojuegos.GalaxyGame.Repositorio;


import com.TiendaVideojuegos.GalaxyGame.Modelo.MCompra;
import com.TiendaVideojuegos.GalaxyGame.Modelo.MVideojuego;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ICompra extends JpaRepository<MCompra,Integer> {
    List<MCompra> findByID (int id_compra);
}
