package com.example.employee_details_processing.controller;




import com.example.employee_details_processing.model.Employee;
import com.example.employee_details_processing.service.EmployeeDbService;
import com.example.employee_details_processing.service.EmployeeJsonService;
import com.example.employee_details_processing.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService dbService;
    private final EmployeeService jsonService;

    public EmployeeController(EmployeeDbService dbService,
                              EmployeeJsonService jsonService) {
        this.dbService = dbService;
        this.jsonService = jsonService;
    }



    private EmployeeService getService(String source) {
        if ("DB".equalsIgnoreCase(source)) return dbService;
        if ("JSON".equalsIgnoreCase(source)) return jsonService;
        throw new IllegalArgumentException("Invalid source. Allowed: DB, JSON");
    }



    @PostMapping
    public ResponseEntity<Employee> create(
            @RequestParam String source,
            @Valid @RequestBody Employee employee) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(getService(source).save(employee));
    }

    @PostMapping("/bulk")
    public ResponseEntity<List<Employee>> createBulk(
            @RequestParam String source,
            @Valid @RequestBody List<Employee> employees) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(getService(source).saveAll(employees));
    }



    @GetMapping("/{id}")
    public ResponseEntity<Employee> getById(
            @RequestParam String source,
            @PathVariable Long id) {

        return ResponseEntity.ok(getService(source).getById(id));
    }

    @GetMapping
    public ResponseEntity<List<Employee>> getAll(
            @RequestParam String source) {

        return ResponseEntity.ok(getService(source).getAll());
    }

    @GetMapping("/count")
    public ResponseEntity<Long> count(
            @RequestParam String source) {

        return ResponseEntity.ok(getService(source).count());
    }



    @GetMapping("/search/name")
    public ResponseEntity<List<Employee>> searchByName(
            @RequestParam String source,
            @RequestParam String name) {

        return ResponseEntity.ok(getService(source).getByName(name));
    }

    @GetMapping("/search/department")
    public ResponseEntity<List<Employee>> searchByDepartment(
            @RequestParam String source,
            @RequestParam String department) {

        return ResponseEntity.ok(getService(source).getByDepartment(department));
    }

    @GetMapping("/search")
    public ResponseEntity<List<Employee>> search(
            @RequestParam String source,
            @RequestParam String name,
            @RequestParam String department) {

        return ResponseEntity.ok(getService(source).search(name, department));
    }



    @PutMapping("/{id}")
    public ResponseEntity<Employee> update(
            @RequestParam String source,
            @PathVariable Long id,
            @Valid @RequestBody Employee employee) {

        return ResponseEntity.ok(getService(source).update(id, employee));
    }



    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @RequestParam String source,
            @PathVariable Long id) {

        getService(source).delete(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteAll(
            @RequestParam String source) {

        getService(source).deleteAll();
        return  ResponseEntity.noContent().build();
    }
}

