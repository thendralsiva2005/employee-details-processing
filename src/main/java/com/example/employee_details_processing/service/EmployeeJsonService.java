package com.example.employee_details_processing.service;




import com.example.employee_details_processing.exception.ResourceNotFoundException;
import com.example.employee_details_processing.model.Employee;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.springframework.stereotype.Service;

import java.io.File;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeeJsonService implements EmployeeService {



    private final ObjectMapper mapper = new ObjectMapper()
            .registerModule(new JavaTimeModule());

    private final File file = new File("emp.json");



    private synchronized List<Employee> read() {
        try {
            if (!file.exists()) {
                return new ArrayList<>();
            }
            return mapper.readValue(file, new TypeReference<>() {});
        } catch (Exception e) {
            throw new RuntimeException("Error reading JSON file", e);
        }
    }

    private synchronized void write(List<Employee> list) {
        try {
            mapper.writeValue(file, list);
        } catch (Exception e) {
            throw new RuntimeException("Error writing JSON file", e);
        }
    }

    private long generateId(List<Employee> list) {
        return list.stream()
                .mapToLong(Employee::getId)
                .max()
                .orElse(0) + 1;
    }



    private void validateUniquePhone(List<Employee> list, String phone) {
        boolean exists = list.stream()
                .anyMatch(e -> e.getPhoneNumber().equalsIgnoreCase(phone));
        if (exists) {
            throw new ResourceNotFoundException("Phone number already exists");
        }
    }

    private void validateUniquePhoneForUpdate(
            List<Employee> list, Long id, String phone) {

        boolean exists = list.stream()
                .anyMatch(e ->
                        !e.getId().equals(id) &&
                                e.getPhoneNumber().equalsIgnoreCase(phone)
                );

        if (exists) {
            throw new ResourceNotFoundException("Phone number already exists");
        }
    }



    @Override
    public Employee save(Employee employee) {
        List<Employee> list = read();

        validateUniquePhone(list, employee.getPhoneNumber());

        employee.setId(generateId(list));
        employee.setJoinDateInternal(LocalDate.now());

        list.add(employee);
        write(list);

        return employee;
    }

    @Override
    public List<Employee> saveAll(List<Employee> employees) {
        List<Employee> list = read();

        for (Employee e : employees) {
            validateUniquePhone(list, e.getPhoneNumber());
            e.setId(generateId(list));
            e.setJoinDateInternal(LocalDate.now());
            list.add(e);
        }

        write(list);
        return employees;
    }



    @Override
    public Employee getById(Long id) {
        return read().stream()
                .filter(e -> e.getId().equals(id))
                .findFirst()
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Employee not found with id: " + id));
    }

    @Override
    public List<Employee> getAll() {
        List<Employee> list = read();
        if (list.isEmpty()) {
            throw new ResourceNotFoundException("No employees found");
        }
        return list;
    }

    @Override
    public long count() {
        return read().size();
    }



    @Override
    public List<Employee> search(String name, String department) {

        boolean hasName = name != null && !name.trim().isEmpty();
        boolean hasDepartment = department != null && !department.trim().isEmpty();

        if (!hasName || !hasDepartment) {
            throw new ResourceNotFoundException(
                    "Both name and department must be provided for search");
        }

        List<Employee> result = read().stream()
                .filter(e -> e.getName().equalsIgnoreCase(name.trim()))
                .filter(e -> e.getDepartment().equalsIgnoreCase(department.trim()))
                .toList();

        if (result.isEmpty()) {
            throw new ResourceNotFoundException(
                    "No employees found with name '" + name +
                            "' in department '" + department + "'");
        }

        return result;
    }

    @Override
    public List<Employee> getByName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new ResourceNotFoundException("Name must be provided");
        }

        List<Employee> list = read().stream()
                .filter(e -> e.getName().equalsIgnoreCase(name.trim()))
                .toList();

        if (list.isEmpty()) {
            throw new ResourceNotFoundException(
                    "No employees found with name: " + name);
        }

        return list;
    }


    @Override
    public List<Employee> getByDepartment(String department) {
        if (department == null || department.trim().isEmpty()) {
            throw new ResourceNotFoundException("Department must be provided");
        }

        List<Employee> list = read().stream()
                .filter(e -> e.getDepartment().equalsIgnoreCase(department.trim()))
                .toList();

        if (list.isEmpty()) {
            throw new ResourceNotFoundException(
                    "No employees found in department: " + department);
        }

        return list;
    }




    @Override
    public Employee update(Long id, Employee employee) {
        List<Employee> list = read();
        Employee existing = getById(id);

        validateUniquePhoneForUpdate(list, id, employee.getPhoneNumber());

        existing.setName(employee.getName());
        existing.setDepartment(employee.getDepartment());
        existing.setPhoneNumber(employee.getPhoneNumber());
        existing.setAddress(employee.getAddress());
        existing.setSalary(employee.getSalary());


        write(list);
        return existing;
    }



    @Override
    public void delete(Long id) {
        List<Employee> list = read();

        boolean removed = list.removeIf(e -> e.getId().equals(id));
        if (!removed) {
            throw new ResourceNotFoundException(
                    "Employee not found with id: " + id);
        }

        write(list);
    }

    @Override
    public void deleteAll() {
        write(new ArrayList<>());
    }
}

