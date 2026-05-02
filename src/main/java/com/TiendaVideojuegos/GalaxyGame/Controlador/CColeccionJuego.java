package com.TiendaVideojuegos.GalaxyGame.Controlador;

import com.TiendaVideojuegos.GalaxyGame.Modelo.MColeccionJuego;
import com.TiendaVideojuegos.GalaxyGame.Modelo.MUsuario;
import com.TiendaVideojuegos.GalaxyGame.Servicio.SColeccionJuego;
import com.TiendaVideojuegos.GalaxyGame.Servicio.SUsuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/coleccionjuego")
//Origen
@CrossOrigin(origins = "*")

public class CColeccionJuego {
    @Autowired
    SColeccionJuego sColeccionJuego; //SColeccionJuego sColeccionJuego=new SColeccionJuego();

    //Adicionar coleccion
    @PostMapping
    public ResponseEntity<?> adicionarColeccion(@RequestBody MColeccionJuego mColeccionJuego) throws Exception{
        try {
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(this.sColeccionJuego.adicionarRegistroColeccion(mColeccionJuego));
        }catch (Exception error){
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

    //Consulta general coleccion
    @GetMapping
    public ResponseEntity<?> consultaGeneralColeccion() throws Exception{
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.sColeccionJuego.consultarRegistroColeccion());
        }catch (Exception error){
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

    //consulta general usuario por llave primaria
    @GetMapping("/{id_coleccion}")
    public ResponseEntity<?> consultaIndividualID(@PathVariable String id_coleccion) throws Exception{
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.sColeccionJuego.consultaIndividualID(id_coleccion));
        }catch (Exception error){
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }


    //consulta individual coleccion por nombre
    @GetMapping("/nombre/{nombrecoleccion}")
    public ResponseEntity<?> consultaIndividualNombre(@PathVariable String nombrecoleccion) throws Exception{
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.sColeccionJuego.consultaIndividualNombre(nombrecoleccion));
        }catch (Exception error){
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }


    //Modificar registro coleccion
    @PutMapping("/{id_coleccion}")
    public ResponseEntity<?> modificarColeccion(@PathVariable String id_coleccion, @RequestBody MColeccionJuego mColeccionJuego){
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.sColeccionJuego.modificarColeccion(id_coleccion,mColeccionJuego));
        }catch (Exception error){
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }


    //Eliminar registro coleccion
    @DeleteMapping("/{id_coleccion}")
    public ResponseEntity<?> eliminarColeccion(@PathVariable String id_coleccion) throws Exception{
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.sColeccionJuego.eliminarColeccion(id_coleccion));
        }catch (Exception error){
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }
}
