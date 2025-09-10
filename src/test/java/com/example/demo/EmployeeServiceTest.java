package com.example.demo;

import com.example.demo.entity.Employee;
import com.example.demo.exception.InvalidAgeEmployeeException;
import com.example.demo.repository.EmployeeRepository;
import com.example.demo.service.EmployeeService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(SpringExtension.class)
public class EmployeeServiceTest {
    @InjectMocks
    private EmployeeService employeeService;
    @Mock
    private EmployeeRepository employeeRepository;

    @Test
    void should_return_employee_when_create_employee() {
        Employee employee = new Employee("Tom", 20, "MALE", 5000.0);
        when(employeeRepository.createEmployee(any(Employee.class))).thenReturn(employee);
        Employee employeeResult = employeeService.createEmployee(employee);
        assertEquals(employeeResult.getAge(), employee.getAge());
    }

    @Test
    void should_throw_exception_when_employee_age_greater_than_65_or_less_than_18() {
        Employee employee = new Employee("Tom", 17, "MALE", 5000.0);
        when(employeeRepository.createEmployee(any(Employee.class))).thenReturn(employee);
        assertThrows(InvalidAgeEmployeeException.class, () -> {
            employeeService.createEmployee(employee);
        });

    }

    @Test
    void should_throw_exception__when_create_employee_with_age_greater_30_and_salary_less_20000() {
        Employee employee = new Employee("Tom", 33, "MALE", 5000.0);
        when(employeeRepository.createEmployee(any(Employee.class))).thenReturn(employee);
        assertThrows(InvalidAgeEmployeeException.class, () -> {
            employeeService.createEmployee(employee);
        });
    }

    @Test
    void should_update_active_status_when_create_employee() {
        Employee employee = new Employee("Tom", 20, "MALE", 5000.0);
        when(employeeRepository.createEmployee(any(Employee.class))).thenReturn(employee);
        Employee employeeResult = employeeService.createEmployee(employee);
        assertEquals(employeeResult.getActivestatus(), employee.getActivestatus());
    }

    @Test
    void should_update_active_status_false_when_delete_employee() {
        Employee employee = new Employee("Tom", 20, "MALE", 5000.0);
        when(employeeRepository.getEmployeeById(1)).thenReturn(employee);
        employeeService.deleteEmployee(1);
        Employee employeeResult = employeeService.getEmployeeById(1);
        assertEquals(employeeResult.getActivestatus(), employee.getActivestatus());
    }

}
