package com.TiendaVideojuegos.GalaxyGame.Servicio;

import com.TiendaVideojuegos.GalaxyGame.Modelo.MUsuario;
import com.TiendaVideojuegos.GalaxyGame.Modelo.MVideojuego;
import com.TiendaVideojuegos.GalaxyGame.Repositorio.IUsuario;
import com.TiendaVideojuegos.GalaxyGame.Repositorio.IVideojuego;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SVideojuego {
    @Autowired
    IVideojuego iVideojuego;
    public SVideojuego(IVideojuego iVideojuego) {this.iVideojuego=iVideojuego;}

    //adicionar videojuego
    public MVideojuego adicionarRegistroVideojuego(MVideojuego mVideojuego) throws Exception{
        try{
            return iVideojuego.save(mVideojuego);
        }catch (Exception error){
            throw new Exception(error.getMessage());
            //adicionar un registro videojuego
        }
    }

    //consulta general videojuego
    public List<MVideojuego> consultarRegistroVideojuego() throws Exception {
        try{
            return iVideojuego.findAll();
        }catch (Exception error){
            throw new Exception(error.getMessage());
        }
    }

    //consulta individual videojuego por llave primaria
    public MVideojuego consultaIndividualID(String id_videojuego) throws Exception{
        try{
            Optional<MVideojuego> registroEncontrado=iVideojuego.findById(id_videojuego);
            if(registroEncontrado.isPresent())
                return registroEncontrado.get();
            else
                throw new Exception("videojuego no registro");
        }catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    //consulta individual videojuego por nombre
    public List<MVideojuego> consultaIndividualNombre(String titulo) throws Exception{
        try {
            return iVideojuego.findByNomVideojuego(titulo);
        }catch (Exception error){
            throw new Exception(error.getMessage());
        }
    }

    //modificar registro videojuego
    public MVideojuego modificarVideojuego(String id_videojuego,MVideojuego mVideojuego ) throws Exception{
        try{
            Optional<MVideojuego> registroEncontrado=iVideojuego.findById(id_videojuego);
            if(registroEncontrado.isPresent()){
                MVideojuego registroNuevo=registroEncontrado.get();
                //Actualizar el registro al guardar
                registroNuevo.setId_videojuego(mVideojuego.getId_videojuego());
                registroNuevo.setTitulo(mVideojuego.getTitulo());
                registroNuevo.setDescripcion(mVideojuego.getDescripcion());
                registroNuevo.setPrecio(mVideojuego.getPrecio());
                registroNuevo.setStock(mVideojuego.getStock());
                registroNuevo.setPlataforma(mVideojuego.getPlataforma());
                registroNuevo.setGenero(mVideojuego.getGenero());
                //Guardar registro en la base de datos a traves de los repositorios
                return iVideojuego.save(registroNuevo);
            }else
                throw new Exception("No se puede modificar porque el videojuego no esta registrado");
        }catch (Exception error){
            throw new Exception(error.getMessage());
        }
    }

    //Eliminar registro videojuego
    public Boolean eliminarVideojuego(String id_videojuego) throws Exception{
        try {
            Optional<MVideojuego> registroEncontrado=iVideojuego.findById(id_videojuego);
            if (registroEncontrado.isPresent()){
                iVideojuego.deleteById(id_videojuego);
                return true;
            }else {
                throw new Exception("No se puede eliminar porque el videojuego no esta registrado");
            }
        }catch (Exception error){
            throw new Exception(error.getMessage());
        }
    }
}
