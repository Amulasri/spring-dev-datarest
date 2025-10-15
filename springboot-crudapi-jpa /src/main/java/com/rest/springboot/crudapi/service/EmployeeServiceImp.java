package com.rest.springboot.crudapi.service;

import com.rest.springboot.crudapi.dao.EmployeeRepo;
import com.rest.springboot.crudapi.model.Employee;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServiceImp implements EmployeeService{

    private EmployeeRepo employeeRepo;


    @Autowired
    public EmployeeServiceImp(EmployeeRepo employeeRepo) {
     this.employeeRepo=employeeRepo;
    }

    @Override
    public List<Employee> findAll() {
        return employeeRepo.findAll();
    }

    @Override
    public Employee findById(int theId) {
        Employee employee= null;
        Optional<Employee> res= employeeRepo.findById(theId);
        if(res.isPresent()){
            employee= res.get();
        }

        else{
            throw  new RuntimeException("did not find the id "+theId);
        }
        return employee;
    }

    //generally service layer itself contains @transaction, but we are doing any kind of update in db we need to add annotation
    @Transactional
    @Override
    public Employee save(Employee employee) {
        return employeeRepo.save(employee);
    }

    @Transactional
    @Override
    public void deleteById(int id) {
        employeeRepo.deleteById(id);

    }

}
