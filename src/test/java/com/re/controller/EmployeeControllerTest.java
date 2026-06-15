package com.re.controller;

import com.re.exception.EmployeeNotFoundException;
import com.re.exception.handler.GlobalHandlerException;
import com.re.model.Employee;
import com.re.service.EmployeeService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = {EmployeeController.class, GlobalHandlerException.class})
public class EmployeeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private EmployeeService employeeService;


    @Test
    public void getAll_Return200AndJsonList() throws Exception {
        Employee employee = new Employee(1L, "John Doe", "IT", 20000);
        when(employeeService.getAllEmployees()).thenReturn(List.of(employee));

        mockMvc.perform(get("/api/employees"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].fullName").value("John Doe"));
    }

    @Test
    public void getById_Found_Return200() throws Exception {
        Employee employee = new Employee(1L, "John Doe", "IT", 20000);
        when(employeeService.getEmployeeById(1L)).thenReturn(employee);

        mockMvc.perform(get("/api/employees/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.fullName").value("John Doe"));
    }

    @Test
    public void getById_NotFound_Return404() throws Exception {
        when(employeeService.getEmployeeById(99L)).thenThrow(new EmployeeNotFoundException("ID người dùng không tồn tại: 99"));

        mockMvc.perform(get("/api/employees/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    public void addEmployee_Success_Return201() throws Exception {
        Employee newEmployee = new Employee();
        newEmployee.setFullName("Jane Doe");
        newEmployee.setDepartment("HR");
        newEmployee.setPrice(15000);
        
        Employee createdEmployee = new Employee(1L, "Jane Doe", "HR", 15000);
        when(employeeService.addEmployee(any(Employee.class))).thenReturn(createdEmployee);

        String jsonRequest = "{\"fullName\":\"Jane Doe\",\"department\":\"HR\",\"price\":15000}";

        mockMvc.perform(post("/api/employees")
                .contentType(MediaType.APPLICATION_JSON)
                .content(jsonRequest))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.fullName").value("Jane Doe"));
    }
}
