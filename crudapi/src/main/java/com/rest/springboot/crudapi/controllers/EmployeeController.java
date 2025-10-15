package com.rest.springboot.crudapi.controllers;

import com.rest.springboot.crudapi.dao.EmployeeDAO;
import com.rest.springboot.crudapi.exceptions.EmployeeErrorResponse;
import com.rest.springboot.crudapi.exceptions.EmployeeNotFoundException;
import com.rest.springboot.crudapi.model.Employee;
import com.rest.springboot.crudapi.service.EmployeeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class EmployeeController {


    private EmployeeService employeeService;

    //quick and dirty: inject employee dao
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    //expose "/employee and return a list of employee
    @GetMapping("/employees")
    public List<Employee> findAll() {
        return employeeService.findAll();
    }


    @GetMapping("/employee/{id}")
    public Employee findById(@PathVariable int id) {

        Employee e = employeeService.findById(id);
        if (e == null) {
            throw new EmployeeNotFoundException("Employee id is not found--" + id);
        }
        return e;
    }

    @PostMapping("/employee/add")
    public Employee addEmployee(@RequestBody Employee employee) {
        employee.setId(0);
        Employee dbEmployee = employeeService.save(employee);
        return dbEmployee;
    }

    @PutMapping("/employee/{id}")
    public Employee updateEmployee(@RequestBody Employee emp) {
        Employee dbEmployee = employeeService.save(emp);
        return emp;
    }

    @DeleteMapping("/employee/{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable int id) {
        Employee employee = employeeService.findById(id);
        if (employee == null) {
            throw new RuntimeException("emp id is not in db" + id);
        }
        employeeService.deleteById(id);
        return ResponseEntity.ok("deleted the employee id" + id);
    }

    //specific handler is specific to REST controller and can't reuse by other controller
    @ExceptionHandler
    public ResponseEntity<EmployeeErrorResponse> handleException(EmployeeNotFoundException ex) {
        EmployeeErrorResponse error = new EmployeeErrorResponse();
        error.setStatus(HttpStatus.NOT_FOUND.value());
        error.setMessage(ex.getMessage());
        error.setTimeStamp(System.currentTimeMillis());
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    //generic handler
    @ExceptionHandler
    public ResponseEntity<EmployeeErrorResponse> handleException(Exception ex) {
        EmployeeErrorResponse error = new EmployeeErrorResponse();
        error.setStatus(HttpStatus.BAD_REQUEST.value());
        error.setMessage(ex.getMessage());
        error.setTimeStamp(System.currentTimeMillis());
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }
}
