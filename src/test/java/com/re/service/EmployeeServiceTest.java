package com.re.service;

import com.re.exception.EmployeeNotFoundException;
import com.re.model.Employee;
import com.re.repository.EmployeeRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class EmployeeServiceTest {
    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private EmployeeService employeeService;

    @Test
    public void getAllEmployees_ReturnList(){
        Employee employee = new Employee(1L, "A", "A", 20000);

        when(employeeRepository.findAll()).thenReturn(List.of(employee));

        List<Employee> result = employeeService.getAllEmployees();

        assertEquals(1, result.size());
        verify(employeeRepository, times(1)).findAll();
    }

    @Test
    public void getById_Found(){
        Employee employee = new Employee(1L, "A", "A", 20000);

        when(employeeRepository.findById(1L)).thenReturn(Optional.of(employee));

        Employee result = employeeService.getEmployeeById(1L);

        assertNotNull(result);
        assertEquals("A", result.getFullName());
        verify(employeeRepository, times(1)).findById(1L);
    }

    @Test
    public void getById_NotFound_ThrowException(){
        when(employeeRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(EmployeeNotFoundException.class, () -> employeeService.getEmployeeById(99L));
        verify(employeeRepository, times(1)).findById(99L);
    }

    @Test
    public void addEmployee_Success(){
        Employee newEmployee = new Employee();
        newEmployee.setFullName("A");

        when(employeeRepository.save(newEmployee)).thenReturn(newEmployee);

        Employee addedEmployee = employeeService.addEmployee(newEmployee);

        assertNotNull(addedEmployee);
        assertEquals("A", addedEmployee.getFullName());
        verify(employeeRepository, times(1)).save(newEmployee);
    }

    @Test
    public void deleteEmployee_RemovesCorrectElement(){
        Employee existingEmployee = new Employee(1L, "A", "A", 20000);

        when(employeeRepository.findById(1L)).thenReturn(Optional.of(existingEmployee));

        employeeService.deleteEmployee(1L);

        verify(employeeRepository, times(1)).findById(1L);
        verify(employeeRepository, times(1)).delete(existingEmployee);
    }
}
