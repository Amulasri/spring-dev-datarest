package com.rest.springboot.crudapi.dao;

import com.rest.springboot.crudapi.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource(path = "members")
public interface EmployeeRepo extends JpaRepository<Employee, Integer> {
    //that its -- no need to write any code
}
