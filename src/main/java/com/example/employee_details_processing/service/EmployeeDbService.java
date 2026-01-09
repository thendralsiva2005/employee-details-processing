package com.example.employee_details_processing.service;





import com.example.employee_details_processing.exception.ResourceNotFoundException;
import com.example.employee_details_processing.model.Employee;
import com.example.employee_details_processing.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class EmployeeDbService implements EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeDbService(EmployeeRepository repository) {
        this.repository = repository;
    }



    @Override
    public Employee save(Employee employee) {
        return repository.save(employee);
    }

    @Override
    public List<Employee> saveAll(List<Employee> employees) {
        return repository.saveAll(employees);
    }



    @Override
    public Employee getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Employee not found with id: " + id));
    }

    @Override
    public List<Employee> getAll() {
        List<Employee> list = repository.findAll();
        if (list.isEmpty()) {
            throw new ResourceNotFoundException("No employees found");
        }
        return list;
    }

    @Override
    public long count() {
        return repository.count();
    }





    @Override
    public List<Employee> getByName(String name) {
        List<Employee> list = repository.findByNameIgnoreCase(name);
        if (list.isEmpty()) {
            throw new ResourceNotFoundException("No employees found with name: " + name);
        }
        return list;
    }

    @Override
    public List<Employee> getByDepartment(String department) {
        List<Employee> list = repository.findByDepartmentIgnoreCase(department);
        if (list.isEmpty()) {
            throw new ResourceNotFoundException("No employees found in department: " + department);
        }
        return list;
    }

    @Override
    public List<Employee> search(String name, String department) {

        if (name == null || name.trim().isEmpty()
                || department == null || department.trim().isEmpty()) {

            throw new ResourceNotFoundException(
                    "Both name and department must be provided for search"
            );
        }

        List<Employee> result =
                repository.findByNameIgnoreCaseAndDepartmentIgnoreCase(
                        name.trim(), department.trim());

        if (result.isEmpty()) {
            throw new ResourceNotFoundException(
                    "No employees found with name '" + name +
                            "' in department '" + department + "'"
            );
        }

        return result;
    }




    @Override
    public Employee update(Long id, Employee employee) {
        Employee existing = getById(id);

        existing.setName(employee.getName());
        existing.setDepartment(employee.getDepartment());
        existing.setPhoneNumber(employee.getPhoneNumber());
        existing.setAddress(employee.getAddress());
        existing.setSalary(employee.getSalary());

        return repository.save(existing);
    }





    @Override
    public void delete(Long id) {
        Employee existing = getById(id);
        repository.delete(existing);
    }

    @Override
    public void deleteAll() {
        repository.deleteAll();
    }
}

