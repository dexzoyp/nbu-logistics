package org.example.service;

import org.example.data.entity.Customer;
import org.example.dto.CustomerDTO;
import org.example.dto.CustomerDetailedDTO;
import org.example.dto.EmployeeDTO;
import org.example.dto.EmployeeDetailedDTO;

import java.util.List;

public interface CustomerService {

    List<CustomerDTO> getCustomers();
    CustomerDetailedDTO getCustomer(long id);
    CustomerDetailedDTO createCustomer(CustomerDetailedDTO customer);
    Customer updateCustomer(CustomerDetailedDTO customer, long id);
    void deleteCustomer(long id);
}
