package com.re.service;

import com.re.exception.EmployeeNotFoundException;
import com.re.model.Employee;
import com.re.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeService {
    private final EmployeeRepository employeeRepository;

    public List<Employee> getAllEmployees(){
        return employeeRepository.findAll();
    }

    public Employee getEmployeeById(Long id){
        return employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException("ID người dùng không tồn tại: " + id));
    }

    public Employee addEmployee(Employee employee){
        return employeeRepository.save(employee);
    }

    public Employee updateEmployee(Long id, Employee updatedEmployee){
        Employee existingEmployee = employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException("ID người dùng không tồn tại: " + id));

        existingEmployee.setFullName(updatedEmployee.getFullName());
        existingEmployee.setDepartment(updatedEmployee.getDepartment());
        existingEmployee.setPrice(updatedEmployee.getPrice());

        employeeRepository.save(existingEmployee);

        return existingEmployee;
    }

    public void deleteEmployee(Long id){
        Employee existingEmployee = employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException("ID người dùng không tồn tại: " + id));

        employeeRepository.delete(existingEmployee);
    }
}
