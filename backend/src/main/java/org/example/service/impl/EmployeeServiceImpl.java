package org.example.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.data.entity.CompanyPartner;
import org.example.data.entity.Employee;
import org.example.data.entity.Office;
import org.example.data.repo.EmployeeRepository;
import org.example.data.repo.OfficeRepository;
import org.example.dto.EmployeeDTO;
import org.example.dto.EmployeeDetailedDTO;
import org.example.service.EmployeeService;
import org.example.util.MapperUtil;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final OfficeRepository officeRepository;
    private final MapperUtil mapperUtil;

    @Override
    public List<EmployeeDTO> getEmployees() {
        return this.mapperUtil
                .mapList(this.employeeRepository.findAll(), EmployeeDTO.class);
    }

    @Override
    public EmployeeDetailedDTO getEmployee(long id) {

        Employee employee = this.employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        EmployeeDetailedDTO edto = new EmployeeDetailedDTO();

        edto.setFirstName(employee.getFirstName());
        edto.setLastName(employee.getLastName());
        edto.setGender(employee.getGender());
        edto.setEmployeeRole(employee.getEmployeeRole());
        edto.setUsername(employee.getUsername());
        edto.setPassword(employee.getPassword());
        edto.setEmail(employee.getEmail());
        edto.setRegistrationDate(employee.getRegistrationDate());
        edto.setOffice(employee.getOffice().getId());

        return edto;
    }

    @Override
    public EmployeeDetailedDTO createEmployee(EmployeeDetailedDTO dto) {
        Office office = this.officeRepository.findById(dto.getOffice())
                .orElseThrow(() -> new RuntimeException("Company not found"));

        Employee employee = new Employee();

        employee.setFirstName(dto.getFirstName());
        employee.setLastName(dto.getLastName());
        employee.setEmail(dto.getEmail());
        employee.setGender(dto.getGender());
        employee.setOffice(office);
        employee.setUsername(dto.getUsername());
        employee.setPassword(dto.getPassword());
        employee.setRegistrationDate(dto.getRegistrationDate());
        employee.setEmployeeRole(dto.getEmployeeRole());

        Employee saved = this.employeeRepository.save(employee);

        EmployeeDetailedDTO response = new EmployeeDetailedDTO();

        response.setFirstName(saved.getFirstName());
        response.setLastName(saved.getLastName());
        response.setEmail(saved.getEmail());
        response.setGender(saved.getGender());
        response.setOffice(saved.getOffice().getId());
        response.setUsername(saved.getUsername());
        response.setPassword(saved.getPassword());
        response.setRegistrationDate(saved.getRegistrationDate());
        response.setEmployeeRole(saved.getEmployeeRole());

        return response;
    }

    @Override
    public EmployeeDetailedDTO updateEmployee(EmployeeDetailedDTO dto, long id) {
        Employee employee = this.employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Partner not found"));

        Office office = this.officeRepository.findById(dto.getOffice())
                .orElseThrow(() -> new RuntimeException("Company not found"));

        employee.setFirstName(dto.getFirstName());
        employee.setLastName(dto.getLastName());
        employee.setEmail(dto.getEmail());
        employee.setGender(dto.getGender());
        employee.setOffice(office);
        employee.setUsername(dto.getUsername());
        employee.setPassword(dto.getPassword());
        employee.setRegistrationDate(dto.getRegistrationDate());
        employee.setEmployeeRole(dto.getEmployeeRole());

        Employee saved = this.employeeRepository.save(employee);
        EmployeeDetailedDTO response = new EmployeeDetailedDTO();

        response.setFirstName(saved.getFirstName());
        response.setLastName(saved.getLastName());
        response.setEmail(saved.getEmail());
        response.setGender(saved.getGender());
        response.setOffice(saved.getOffice().getId());
        response.setUsername(saved.getUsername());
        response.setPassword(saved.getPassword());
        response.setRegistrationDate(saved.getRegistrationDate());
        response.setEmployeeRole(saved.getEmployeeRole());

        return response;
    }

    @Override
    public void deleteEmployee(long id) {
        Employee employee = this.employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        this.employeeRepository.delete(employee);
    }

}
