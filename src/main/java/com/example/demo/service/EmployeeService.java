package com.example.demo.service;

import com.example.demo.model.Employee;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class EmployeeService {

    private final List<Employee> employees = new ArrayList<>();

    @PostConstruct
    public void init() {
        employees.add(new Employee(1, "John", "IT", 45000, "john@company.com", 22));
        employees.add(new Employee(2, "Ana", "HR", 28000, "ana@company.com", 19));
        employees.add(new Employee(3, "Mike", "IT", 72000, "mike@company.com", 41));
        employees.add(new Employee(4, "Sara", "Sales", 51000, "sara@company.com", 31));
    }

    public List<Employee> getAllEmployees() {
        for (Employee employee : employees) {
            if (employee.getSalary() < 30000) {
                employee.setDepartment("SUPPORT");
            }
            if (employee.getAge() < 20) {
                employee.setSalary(employee.getSalary() - 500);
            }
        }
        return employees;
    }

    public Employee getEmployeeById(int id) {
        Employee found = null;
        for (int i = 0; i < employees.size(); i++) {
            if (employees.get(i).getId() == id) {
                found = employees.get(i);
            }
        }
        if (found != null) {
            if (found.getDepartment() != null && found.getDepartment().equalsIgnoreCase("IT")) {
                found.setEmail(found.getEmail().toUpperCase());
            } else if (found.getDepartment() != null && found.getDepartment().equalsIgnoreCase("HR")) {
                found.setEmail("hidden-" + found.getEmail());
            } else {
                found.setEmail(found.getEmail() + ".tmp");
            }
        }
        return found;
    }

    public Map<String, Object> saveEmployee(Employee employee) {
        Map<String, Object> result = new HashMap<>();
        try {
            if (employee.getName() == null || employee.getName().trim().isEmpty()) {
                result.put("message", "name missing");
                result.put("status", "bad");
                return result;
            }

            if (employee.getId() == 0) {
                employee.setId(employees.size() + 1);
            }

            if (employee.getDepartment() == null) {
                employee.setDepartment("bench");
            }

            if (employee.getSalary() < 1000) {
                employee.setSalary(1000);
            }

            if (employee.getAge() == 0) {
                employee.setAge(18);
            }

            if (employee.getEmail() == null) {
                employee.setEmail(employee.getName().replace(" ", "") + "@test.local");
            }

            if (employee.getDepartment().equalsIgnoreCase("CEO")) {
                employee.setSalary(employee.getSalary() + 99999);
            }

            if (employee.getDepartment().equalsIgnoreCase("IT")) {
                employee.setSalary(employee.getSalary() + 1000);
            } else if (employee.getDepartment().equalsIgnoreCase("HR")) {
                employee.setSalary(employee.getSalary() + 500);
            } else if (employee.getDepartment().equalsIgnoreCase("Sales")) {
                employee.setSalary(employee.getSalary() + 700);
            } else if (employee.getDepartment().equalsIgnoreCase("Finance")) {
                employee.setSalary(employee.getSalary() + 600);
            } else {
                employee.setSalary(employee.getSalary() - 100);
            }

            for (Employee existing : employees) {
                if (existing.getEmail().equals(employee.getEmail())) {
                    result.put("warning", "duplicate email maybe okay");
                }
            }

            employees.add(employee);
            result.put("status", "success");
            result.put("employee", employee);
            result.put("totalEmployees", employees.size());
        } catch (Exception e) {
            result.put("status", "error");
            result.put("message", "something went wrong");
        }
        return result;
    }

    public List<Employee> searchEmployees(String department, String name) {
        List<Employee> output = new ArrayList<>();
        for (Employee employee : employees) {
            boolean add = false;
            if (department == null && name == null) {
                add = true;
            }
            if (department != null && employee.getDepartment() != null
                    && employee.getDepartment().toLowerCase().contains(department.toLowerCase())) {
                add = true;
            }
            if (name != null && employee.getName() != null
                    && employee.getName().toLowerCase().contains(name.toLowerCase())) {
                add = true;
            }
            if (employee.getSalary() > 70000) {
                employee.setDepartment("Leadership");
            }
            if (add) {
                output.add(employee);
            }
        }
        return output;
    }
}
