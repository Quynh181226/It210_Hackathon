package com.employee.repository;

import com.employee.model.Employee;
import org.springframework.stereotype.Repository;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;

@Repository
public class EmployeeRepository {
    private final Map<String, Employee> employeeStore = new LinkedHashMap<>();

    public List<Employee> findAll() {
        return employeeStore.values().stream().sorted(Comparator.comparing(Employee::getId)).toList();
    }

    public List<Employee> search(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return findAll();
        }

        String normalizedKeyword = keyword.trim().toLowerCase(Locale.ROOT);
        return employeeStore.values().stream()
                .filter(emp -> {
                    String name = emp.getFullName() == null ? "" : emp.getFullName().toLowerCase(Locale.ROOT);
                    String position = emp.getPosition() == null ? "" : emp.getPosition().toLowerCase(Locale.ROOT);
                    return name.contains(normalizedKeyword) || position.contains(normalizedKeyword);
                })
                .toList();
    }

    public Optional<Employee> findById(String id) {
        return Optional.ofNullable(employeeStore.get(id));
    }

    public Employee save(Employee employee) {
        employeeStore.put(employee.getId(), employee);
        return employee;
    }

    public void deleteById(String id) {
        employeeStore.remove(id);
    }
}