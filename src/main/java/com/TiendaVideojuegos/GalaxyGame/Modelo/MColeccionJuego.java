package com.TiendaVideojuegos.GalaxyGame.Modelo;


import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "coleccionjuego")
public class MColeccionJuego {
    @Id
    @Column(name = "id_coleccion", length = 15,nullable = false)
    Integer Id_coleccion;
    @Column(name = "nombrecoleccion", length = 30,nullable = false)
    String NombreColeccion;
    @Column(name = "descripcioncoleccion", length = 150,nullable = false)
    String DescripcionColeccion;
    @Column(name = "generocoleccion", length = 25,nullable = false)
    String GeneroColeccion;

    //Relaciones

    @OneToMany(mappedBy = "mColeccionJuego")
    @JsonManagedReference
    List<MColeccionDetalle> mColeccionDetalles;

    @OneToMany(mappedBy = "mColeccionJuego")
    @JsonManagedReference
    List<MDetalleCompra> mDetalleCompras;

    //Constructor

    public MColeccionJuego(Integer id_coleccion, String nombreColeccion, String descripcionColeccion, String generoColeccion) {
        Id_coleccion = id_coleccion;
        NombreColeccion = nombreColeccion;
        DescripcionColeccion = descripcionColeccion;
        GeneroColeccion = generoColeccion;
    }


    //Encapsular


    public Integer getId_coleccion() {
        return Id_coleccion;
    }

    public void setId_coleccion(Integer id_coleccion) {
        Id_coleccion = id_coleccion;
    }

    public String getNombreColeccion() {
        return NombreColeccion;
    }

    public void setNombreColeccion(String nombreColeccion) {
        NombreColeccion = nombreColeccion;
    }

    public String getDescripcionColeccion() {
        return DescripcionColeccion;
    }

    public void setDescripcionColeccion(String descripcionColeccion) {
        DescripcionColeccion = descripcionColeccion;
    }

    public String getGeneroColeccion() {
        return GeneroColeccion;
    }

    public void setGeneroColeccion(String generoColeccion) {
        GeneroColeccion = generoColeccion;
    }
}
