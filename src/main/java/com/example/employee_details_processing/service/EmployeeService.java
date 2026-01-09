package com.example.employee_details_processing.service;





import com.example.employee_details_processing.model.Employee;

import java.util.List;


public interface EmployeeService {


    Employee save(Employee employee);
    List<Employee> saveAll(List<Employee> employees);


    Employee getById(Long id);
    List<Employee> getAll();
    long count();



    List<Employee> getByName(String name);
    List<Employee> getByDepartment(String department);
    List<Employee> search(String name, String department);


    Employee update(Long id, Employee employee);



    void delete(Long id);
    void deleteAll();
}

