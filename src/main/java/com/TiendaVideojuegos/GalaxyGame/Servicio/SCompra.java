package com.TiendaVideojuegos.GalaxyGame.Servicio;



import com.TiendaVideojuegos.GalaxyGame.Modelo.MCompra;
import com.TiendaVideojuegos.GalaxyGame.Modelo.MUsuario;
import com.TiendaVideojuegos.GalaxyGame.Repositorio.ICompra;
import com.TiendaVideojuegos.GalaxyGame.Repositorio.IUsuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SCompra {

    @Autowired
    ICompra iCompra;
    public SCompra(ICompra iCompra) {this.iCompra=iCompra;}
    //consulta general compra
    public List<MCompra> consultarCompra() throws Exception {
        try{
            return iCompra.findAll();
        }catch (Exception error){
            throw new Exception(error.getMessage());
        }
    }
}
