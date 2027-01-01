package org.example.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.data.entity.Company;
import org.example.data.entity.Customer;
import org.example.data.entity.Employee;
import org.example.data.entity.Office;
import org.example.data.repo.CompanyRepository;
import org.example.data.repo.CustomerRepository;
import org.example.data.repo.OfficeRepository;
import org.example.dto.*;
import org.example.service.CustomerService;
import org.example.service.OfficeService;
import org.example.util.MapperUtil;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OfficeServiceImpl implements OfficeService {

    private final CompanyRepository companyRepository;
    private final OfficeRepository officeRepository;

    private final MapperUtil mapperUtil;

    @Override
    public List<OfficeDTO> getOffices() {
        return this.mapperUtil
                .mapList(this.officeRepository.findAll(), OfficeDTO.class);
    }

    @Override
    public OfficeDetailedDTO getOffice(long id) {

        Office found = this.officeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Office not found"));

        OfficeDetailedDTO office = new OfficeDetailedDTO();

        office.setId(found.getId());
        office.setName(found.getName());
        office.setAddress(found.getAddress());
        office.setEmail(found.getEmail());
        office.setPhone(found.getPhone());
        office.setRegistrationDate(found.getRegistrationDate());

        Set<EmployeeSimpleDTO> employees = new HashSet<>();

        for (Employee employee : found.getEmployees()) {

            EmployeeSimpleDTO simpleDTO = new EmployeeSimpleDTO();

            simpleDTO.setFirstName(employee.getFirstName());
            simpleDTO.setLastName(employee.getLastName());
            simpleDTO.setEmployeeRole(employee.getEmployeeRole());

            employees.add(simpleDTO);
        }

        office.setEmployees(employees);

        return office;
    }


    @Override
    public OfficeDetailedDTO createOffice(OfficeDTO dto) {
        Company company = this.companyRepository.findById(1L)   // We have only one company with id = 1
                .orElseThrow(() -> new RuntimeException("Office not found"));

        Office office = new Office();

        office.setName(dto.getName());
        office.setAddress(dto.getAddress());
        office.setEmail(dto.getEmail());
        office.setPhone(dto.getPhone());
        office.setRegistrationDate(dto.getRegistrationDate());
        office.setCompany(company);

        Office saved = this.officeRepository.save(office);

        OfficeDetailedDTO response = new OfficeDetailedDTO();

        response.setName(saved.getName());
        response.setEmail(saved.getEmail());
        response.setPhone(saved.getPhone());
        response.setAddress(saved.getAddress());
        response.setRegistrationDate(saved.getRegistrationDate());
        response.setRegistrationDate(saved.getRegistrationDate());

        return response;
    }


    @Override
    public OfficeDetailedDTO updateOffice(OfficeDetailedDTO dto, long id) {
        Office office = this.officeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Office not found"));

        office.setName(dto.getName());
        office.setAddress(dto.getAddress());
        office.setEmail(dto.getEmail());
        office.setPhone(dto.getPhone());
        office.setRegistrationDate(dto.getRegistrationDate());


        Office saved = this.officeRepository.save(office);
        OfficeDetailedDTO response = new OfficeDetailedDTO();
        response.setName(saved.getName());
        response.setEmail(saved.getEmail());
        response.setPhone(saved.getPhone());
        response.setAddress(saved.getAddress());
        response.setRegistrationDate(saved.getRegistrationDate());

        return response;
    }

    @Override
    public void deleteOffice(long id) {
        Office office = this.officeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Office not found"));

        this.officeRepository.delete(office);
    }

}
