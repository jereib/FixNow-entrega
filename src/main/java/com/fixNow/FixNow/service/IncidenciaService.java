package com.fixNow.FixNow.service;

//importaciones del modelo, repositorio y tambien el service
import com.fixNow.FixNow.model.Incidencia;
import com.fixNow.FixNow.repository.IncidenciaRepository;
import org.springframework.stereotype.Service;

//importacion de List y Optional para los metodos
import java.util.List;
import java.util.Optional;


@Service
public class IncidenciaService {
    //metodo abstracto, que es por asi decirlo como un molde para los metodos usando el repositorio
    private final IncidenciaRepository incidenciaRepository;

    //metodo para declarar el repositorio
    public IncidenciaService(IncidenciaRepository incidenciaRepository){
        this.incidenciaRepository = incidenciaRepository;

    }

    //metodo para listar las incidencias
    public List<Incidencia> listarIncidencias(){
        return incidenciaRepository.findAll();

    }
    //metodo para buscar las incidencias mediante su id
    public Incidencia buscarPorId(Integer id){
        Optional<Incidencia> incidencia = incidenciaRepository.findById(id);


        return incidencia.orElse(null);

    }

    //metodo para guardar incidencias
    public Incidencia guardarIncidencia(Incidencia incidencia){
        return incidenciaRepository.save(incidencia);

    }

    //verifica si existe la incidencia por su id
    public boolean existePorId(Integer id){
        return incidenciaRepository.existsById(id);

    }

    //elimina incidencias buscando su id
    public void eliminarIncidencia(Integer id){
        incidenciaRepository.deleteById(id);

    }



}
