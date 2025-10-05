package edu.iudigital.mvc_ejercicio.repository;

import edu.iudigital.mvc_ejercicio.model.EmployeeEntity;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends CrudRepository<EmployeeEntity, Long> {
}