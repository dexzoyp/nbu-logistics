package org.example.service;

import org.example.data.entity.Employee;
import org.example.dto.CompanyDTO;
import org.example.dto.EmployeeDTO;
import org.example.dto.EmployeeDetailedDTO;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

public interface EmployeeService {

    List<EmployeeDTO> getEmployees();
    EmployeeDetailedDTO getEmployee(long id);
    EmployeeDetailedDTO createEmployee(EmployeeDetailedDTO employee);
    EmployeeDetailedDTO updateEmployee(EmployeeDetailedDTO employee, long id);
    void deleteEmployee(long id);
}
