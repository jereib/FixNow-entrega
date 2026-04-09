package com.fixNow.FixNow.controller;

//importaciones del modelo y del service
import com.fixNow.FixNow.model.Incidencia;
import com.fixNow.FixNow.service.IncidenciaService;

//importaciones del ResponseEntity, del annotation y del HttpStatus
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

//importacion de List
import java.util.List;

//codigo de manejo de errores y de busqueda de incidencias
@RestController
@RequestMapping("/api/incidencias")
public class IncidenciaController {

    //metodo abstracto del Service
    private final IncidenciaService incidenciaService;


    //declaracion del Service
    public IncidenciaController(IncidenciaService incidenciaService){
        this.incidenciaService = incidenciaService;

    }



    //para listar las incidencias, si hay un error, se mostrara el mensaje "error al listar incidencias"
    @GetMapping
    public ResponseEntity<?> listarIncidencias(){
        try{

            List<Incidencia> incidencias = incidenciaService.listarIncidencias();
            return ResponseEntity.ok(incidencias);
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("error al listar incidencias");

        }

    }



    //metodo para buscar incidencias mediante su id, si no existe un id, se dara un mensaje de que ese id no existe, algun otro
    // error se mostrara por mensaje que hubo un error
    @GetMapping({"/{id}"})
    public ResponseEntity<?> buscarPorId(@PathVariable Integer id) {
        try {
            Incidencia incidencia = this.incidenciaService.buscarPorId(id);
            return incidencia == null ? ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("incidencia no encontrada") : ResponseEntity.ok(incidencia);

        } catch (Exception var3) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("error al buscar la incidencia");
        }
    }


    //metodo para actualizar incidencias mediante su id, si no existe el id de la incidencia se mostrara un mensaje de error, si
    // el id existe, se actualizara correctamente
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarIncidencia(@PathVariable Integer id,@RequestBody Incidencia incidencia){
        try{
            if(!this.incidenciaService.existePorId(id)){
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("registro no existente");

            }else{
                incidencia.setId(id);
                Incidencia incidenciaActualizada = this.incidenciaService.guardarIncidencia(incidencia);
                return ResponseEntity.ok(incidencia);

            }
        }catch (Exception var3){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error al actualizar la incidencia");

        }

    }



    //metodo para guardar incidencias usando POST, si un campo que es obligatorio esta vacio se mostrara un mensaje de que es obligatorio, si se
    // guarda una incidencia con un id que ya existe, dara error y mostrara un mensaje
    @PostMapping
    public ResponseEntity<?> guardarIncidencias(@RequestBody Incidencia incidencia){
        try{
            if (incidencia.getDescripcion() == null || incidencia.getEstado() == null
                    || incidencia.getTitulo() == null || incidencia.getPrioridad() == null
                || incidencia.getUsuarioReportante() == null){
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body("todos los campos son obligatorios");

            }

            if (incidenciaService.existePorId(incidencia.getId())){
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body("ya existe una incidencia con ese id");

            }

            Incidencia nuevaIncidencia = incidenciaService.guardarIncidencia(incidencia);

            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(nuevaIncidencia);
        }catch(Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("error al guardar la incidencia");

        }
    }


    //metodo para eliminar una incidencia por id, si no existe ese id se mostrara un error y un mensaje, si existe ese id, se mostrara
    // un mensaje de que se elimino correctamente
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarIncidencia(@PathVariable Integer id){
        try{
            if (!incidenciaService.existePorId(id)) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Incidencia no encontrada");

            }
            incidenciaService.eliminarIncidencia(id);

            return ResponseEntity.ok("incidencia eliminada correctamente");


        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error al eliminar la incidencia");

        }

    }

}

