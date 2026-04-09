package com.fixNow.FixNow.repository;

//importaciones del modelo que esta nombrado como incidencia, y tambien el JpaRepository que es para unir el service con el controller
import com.fixNow.FixNow.model.Incidencia;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IncidenciaRepository extends JpaRepository<Incidencia, Integer> {
}
