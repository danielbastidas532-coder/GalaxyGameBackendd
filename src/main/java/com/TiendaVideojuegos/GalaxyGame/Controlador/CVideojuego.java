package com.TiendaVideojuegos.GalaxyGame.Controlador;

import com.TiendaVideojuegos.GalaxyGame.Modelo.MUsuario;
import com.TiendaVideojuegos.GalaxyGame.Modelo.MVideojuego;
import com.TiendaVideojuegos.GalaxyGame.Servicio.SVideojuego;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/videojuego")
//Origen
@CrossOrigin(origins = "*")

public class CVideojuego {
    @Autowired
    SVideojuego sVideojuego; //SVideojuego sVideojuego=new SVideojuego();

    //Adicionar videojuego
    @PostMapping
    public ResponseEntity<?> adicionarRegistroVideojuego(@RequestBody MVideojuego mVideojuego) throws Exception{
        try {
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(this.sVideojuego.adicionarRegistroVideojuego(mVideojuego));
        }catch (Exception error){
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

    //Consulta general videojuego
    @GetMapping
    public ResponseEntity<?> consultaGeneralVideojuego() throws Exception{
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.sVideojuego.consultarRegistroVideojuego());
        }catch (Exception error){
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

    //consulta general videojuego por llave primaria
    @GetMapping("/{id_videojuego}")
    public ResponseEntity<?> consultaIndividualID(@PathVariable String id_videojuego) throws Exception{
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.sVideojuego.consultaIndividualID(id_videojuego));
        }catch (Exception error){
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

    //consulta individual videojuego por nombre
    @GetMapping("/nombre/{titulo}")
    public ResponseEntity<?> consultaIndividualNombre(@PathVariable String titulo) throws Exception{
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.sVideojuego.consultaIndividualNombre(titulo));
        }catch (Exception error){
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }


    //Modificar registro videojuego
    @PutMapping("/{id_videojuego}")
    public ResponseEntity<?> modificarVideojuego(@PathVariable String id_videojuego, @RequestBody MVideojuego mVideojuego){
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.sVideojuego.modificarVideojuego(id_videojuego,mVideojuego));
        }catch (Exception error){
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

    //Eliminar registro videojuego
    @DeleteMapping("/{id_videojuego}")
    public ResponseEntity<?> eliminarVideojuego(@PathVariable String id_videojuego) throws Exception{
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.sVideojuego.eliminarVideojuego(id_videojuego));
        }catch (Exception error){
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }
}
