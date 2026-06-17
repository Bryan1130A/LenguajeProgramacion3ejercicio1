package com.itsqmet.conexion_db_ves.model;

import com.itsqmet.conexion_db_ves.model.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmpleadoRepository extends JpaRepository<Empleado, Long> {

    List<Empleado> findByApellido(String apellido);

}