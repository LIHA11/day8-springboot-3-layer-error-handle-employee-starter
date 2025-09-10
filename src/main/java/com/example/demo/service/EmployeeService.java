package com.example.demo.service;

import com.example.demo.entity.Employee;
import com.example.demo.exception.InvaliSalaryEmployeeException;
import com.example.demo.exception.InvalidAgeEmployeeException;
import com.example.demo.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Objects;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    public List<Employee> getEmployees(String gender, Integer page, Integer size) {
        return employeeRepository.getEmployees(gender, page, size);
    }

    public Employee getEmployeeById(@PathVariable int id) {
        Employee employee = employeeRepository.getEmployeeById(id);
        if (employee == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found with id: " + id);
        }
        return employee;
    }

    public Employee createEmployee(Employee employee) {
        if (employee.getAge() == null) {
            throw new InvalidAgeEmployeeException("Employee age is null");
        }
        if (employee.getAge() < 18 || employee.getAge() > 65) {
            throw new InvalidAgeEmployeeException("Employee age is invalid: " + employee.getAge());
        }
        if (employee.getAge() >= 30 && employee.getSalary() < 20000) {
            throw new InvaliSalaryEmployeeException("Employee salary is too low for age: " + employee.getAge());
        }
        employee.setActivestatus(true);
        return employeeRepository.createEmployee(employee);
    }

    public void empty() {
        employeeRepository.empty();
    }

    public Employee updateEmployee(@PathVariable int id, @RequestBody Employee updatedEmployee) {
        Employee found = getEmployeeById(id);
        if (found.getActivestatus() == false) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee has already left the company ");
        }
        return employeeRepository.updateEmployee(id, updatedEmployee);
    }

    public void deleteEmployee(@PathVariable int id) {
        Employee found = getEmployeeById(id);
        if (found == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found with id: " + id);
        }
        if (found.getActivestatus() == false) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee has already left the company ");
        }
        found.setActivestatus(false);
        employeeRepository.updateEmployee(id, found);
//        employeeRepository.deleteEmployee(id);
    }

}
