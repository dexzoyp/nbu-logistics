package org.example.web.api;


import lombok.RequiredArgsConstructor;
import org.example.data.entity.Employee;
import org.example.dto.CompanyDTO;
import org.example.dto.EmployeeDTO;
import org.example.dto.EmployeeDetailedDTO;
import org.example.service.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/admin/employees")
public class EmployeeApiController {

    private final EmployeeService employeeService;

    @GetMapping
    public List<EmployeeDTO> getEmployees() {
        return this.employeeService.getEmployees();
    }

    @GetMapping("/{id}")
    public EmployeeDetailedDTO getEmployee(@PathVariable long id) {
        return this.employeeService.getEmployee(id);
    }

    @PostMapping("/add-employee")
    public EmployeeDetailedDTO addEmployee(@RequestBody EmployeeDetailedDTO employee) {
        return this.employeeService.createEmployee(employee);
    }

    //@PostMapping
    //public Company createCompanyPartner(@RequestBody Company company) {
    //    return this.companyService.createCompany(company);
    //}


    @PutMapping("/edit-employee/{id}")
    public EmployeeDetailedDTO updateCompany(@RequestBody EmployeeDetailedDTO employee, @PathVariable long id) {
        return this.employeeService.updateEmployee(employee, id);
    }

    @DeleteMapping("/{id}")
    public void deleteEmployee(@PathVariable long id) {
        this.employeeService.deleteEmployee(id);
    }


}
