package com.sts.boot.example.controller;

import com.sts.boot.example.model.Employee;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/employee") // localhost:8080/employee
public class EmployeeController {

    private Map<Integer, Employee> map = new HashMap<>();

    public EmployeeController() {
        map.put(123, new Employee(123, "John", "Developer", 5.0f, "Java, Spring Boot"));
        map.put(234, new Employee(234, "Jane", "Tester", 3.0f, "Selenium, JUnit"));
        map.put(345, new Employee(345, "Mike", "Manager", 10.0f, "Project Management"));
    }

    @GetMapping("/health-check")
    public String healthCheck() {
        return "Application is up and running...";
    }

    //https://localhost:9090/employee
    @GetMapping
    public List<Employee> getAllEmployees() {
        Collection<Employee> collection = map.values();
        return new ArrayList<>(collection);
    }

    //https://localhost:9090/employee/12322222
    @GetMapping("{empId}")
    public Employee getEmployeeById(@PathVariable("empId") int employeeId) {
        Employee employee = map.get(employeeId);
        return employee;
    }

    //https://localhost:9090/employee/123
    @DeleteMapping("{empId}")
    public String deleteEmployeeById(@PathVariable int empId) {
        Employee removedEmployee = map.remove(empId);
        if (removedEmployee == null) {
            return "Employee Not found with EmpId=" + empId;
        }
        return "Successfully deleted employee with EmpId=" + empId;
    }

    //https://localhost:9090/employee/
    @PostMapping
    public String save(@RequestBody Employee employee) {
        Employee oldEMployee = map.put(employee.getEmpId(), employee);
        return "Successfully Saved employee";
    }


    //https://localhost:9090/employee
    @PutMapping // Only Skill can update
    public String update(@RequestBody Employee employee) { //123, Kafka
        Employee employee1 = map.get(employee.getEmpId());  //

        if (employee1 == null) {
            return "Employee Not found with EmpId=" + employee.getEmpId();
        } else {
            // employee1= new Employee(123, "John", "Developer", 5.0f, "Java, Spring Boot")

            String existingSkills = employee1.getSkills(); // Java, Spring Boot

            String updatedSkills = existingSkills.concat(", ").concat(employee.getSkills()); // Java, Spring Boot Kafka,

            employee1.setSkills(updatedSkills);  // employee1= new Employee(123, "John", "Developer", 5.0f, " Java, Spring Boot Kafka")

            Employee updatedEmployee = map.put(employee.getEmpId(), employee1);

            if (updatedEmployee != null) {
                return "Successfully updated employee with skill=" + updatedSkills;
            } else {
                return "something went wrong...";
            }

        }
    }


}
