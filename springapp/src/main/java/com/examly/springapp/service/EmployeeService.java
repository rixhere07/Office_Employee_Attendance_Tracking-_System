package com.examly.springapp.service;

import com.examly.springapp.model.Employee;
import java.util.List;

public interface EmployeeService {
    Employee save(Employee employee);
    Employee findById(Long id);
    Employee update(Long id, Employee employee);
    List<Employee> findAll();
}