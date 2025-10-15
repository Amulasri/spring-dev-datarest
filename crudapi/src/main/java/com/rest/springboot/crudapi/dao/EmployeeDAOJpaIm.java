package com.rest.springboot.crudapi.dao;

import com.rest.springboot.crudapi.model.Employee;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class EmployeeDAOJpaIm implements EmployeeDAO{

    //define a field for entity manager
    private EntityManager entityManager;

    public EmployeeDAOJpaIm(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    public List<Employee> findAll() {
        TypedQuery<Employee> employeeTypedQuery= entityManager.createQuery("from Employee", Employee.class);
        List<Employee> employeeList = employeeTypedQuery.getResultList();
        return employeeList;
    }

    @Override
    public Employee findById(int theId) {
        Employee employee= entityManager.find(Employee.class,theId);
        return employee;
    }

    @Override
    public Employee save(Employee employee) {
        //if id =0 insert/save else update
        Employee  employeeSave= entityManager.merge(employee);
        return employee;
    }

    @Override
    public void deleteById(int id) {

        Employee findEmployee= entityManager.find(Employee.class,id);
        entityManager.remove(findEmployee);
    }


}
