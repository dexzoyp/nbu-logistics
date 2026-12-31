package org.example.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.data.entity.Customer;
import org.example.data.entity.Employee;
import org.example.data.entity.Office;
import org.example.data.repo.CustomerRepository;
import org.example.data.repo.EmployeeRepository;
import org.example.data.repo.OfficeRepository;
import org.example.dto.CustomerDTO;
import org.example.dto.CustomerDetailedDTO;
import org.example.dto.EmployeeDTO;
import org.example.dto.EmployeeDetailedDTO;
import org.example.service.CustomerService;
import org.example.service.EmployeeService;
import org.example.util.MapperUtil;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    private final MapperUtil mapperUtil;

    @Override
    public List<CustomerDTO> getCustomers() {
        return this.mapperUtil
                .mapList(this.customerRepository.findAll(), CustomerDTO.class);
    }

    @Override
    public CustomerDetailedDTO getCustomer(long id) {

        Customer customer = this.customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        CustomerDetailedDTO cdto = new CustomerDetailedDTO();

        cdto.setFirstName(customer.getFirstName());
        cdto.setLastName(customer.getLastName());
        cdto.setGender(customer.getGender());
        cdto.setUsername(customer.getUsername());
        cdto.setPassword(customer.getPassword());
        cdto.setEmail(customer.getEmail());
        cdto.setRegistrationDate(customer.getRegistrationDate());


        return cdto;
    }

    @Override
    public CustomerDetailedDTO createCustomer(CustomerDetailedDTO dto) {

        Customer customer = new Customer();

        customer.setFirstName(dto.getFirstName());
        customer.setLastName(dto.getLastName());
        customer.setEmail(dto.getEmail());
        customer.setGender(dto.getGender());
        customer.setUsername(dto.getUsername());
        customer.setPassword(dto.getPassword());
        customer.setRegistrationDate(dto.getRegistrationDate());

        Customer saved = this.customerRepository.save(customer);

        CustomerDetailedDTO response = new CustomerDetailedDTO();

        response.setFirstName(saved.getFirstName());
        response.setLastName(saved.getLastName());
        response.setEmail(saved.getEmail());
        response.setGender(saved.getGender());
        response.setUsername(saved.getUsername());
        response.setPassword(saved.getPassword());
        response.setRegistrationDate(saved.getRegistrationDate());

        return response;
    }

    @Override
    public Customer updateCustomer(CustomerDetailedDTO dto, long id) {
        Customer customer = this.customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        customer.setFirstName(dto.getFirstName());
        customer.setLastName(dto.getLastName());
        customer.setEmail(dto.getEmail());
        customer.setGender(dto.getGender());
        customer.setUsername(dto.getUsername());
        customer.setPassword(dto.getPassword());
        customer.setRegistrationDate(dto.getRegistrationDate());


        return this.customerRepository.save(customer);
    }

    @Override
    public void deleteCustomer(long id) {
        Customer customer = this.customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        this.customerRepository.delete(customer);
    }

}
