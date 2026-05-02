package com.TiendaVideojuegos.GalaxyGame.Repositorio;

import com.TiendaVideojuegos.GalaxyGame.Modelo.MUsuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository

public interface IUsuario extends JpaRepository<MUsuario,Integer> {
    List<MUsuario> findByNombre (String nombre);

    Optional<MUsuario> findById(String idUsuario);

    void deleteById(String idUsuario);
}
