package com.TiendaVideojuegos.GalaxyGame.Modelo;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "compra")

public class MCompra {

    @Id
    @Column(name = "id_compra",length = 15,nullable = false)
    Integer Id_compra;
    @Column(name = "id_usuario", length = 15, nullable = false)
    Integer Id_Usuario;
    @Column(name = "fecha",length = 15,nullable = false)
    LocalDate fecha;
    @Column(name = "total",length = 10,nullable = false)
    String total;

    //Relaciones
    @OneToMany(mappedBy = "mCompra")
    List<MDetalleCompra> mDetalleCompras;

    @ManyToOne
    @JoinColumn(name = "PKusuario",referencedColumnName = "id_usuario")
    MUsuario mUsuario;
    //Constructor

    public MCompra(Integer id_compra, Integer id_Usuario, LocalDate fecha, String total) {
        Id_compra = id_compra;
        Id_Usuario = id_Usuario;
        this.fecha = fecha;
        this.total = total;
    }


    //Encapsular


    public Integer getId_compra() {
        return Id_compra;
    }

    public void setId_compra(Integer id_compra) {
        Id_compra = id_compra;
    }

    public Integer getId_Usuario() {
        return Id_Usuario;
    }

    public void setId_Usuario(Integer id_Usuario) {
        Id_Usuario = id_Usuario;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getTotal() {
        return total;
    }

    public void setTotal(String total) {
        this.total = total;
    }
}
