package org.example.web.api;


import lombok.RequiredArgsConstructor;
import org.example.data.entity.Customer;
import org.example.dto.CustomerDTO;
import org.example.dto.CustomerDetailedDTO;
import org.example.dto.EmployeeDTO;
import org.example.dto.EmployeeDetailedDTO;
import org.example.service.CustomerService;
import org.example.service.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/admin/customers")
public class CustomerApiController {

    private final CustomerService customerService;

    @GetMapping
    public List<CustomerDTO> getCustomer() {
        return this.customerService.getCustomers();
    }

    @GetMapping("/{id}")
    public CustomerDetailedDTO getCustomer(@PathVariable long id) {
        return this.customerService.getCustomer(id);
    }

    @PostMapping("/add-customer")
    public CustomerDetailedDTO addCustomer(@RequestBody CustomerDetailedDTO customer) {
        return this.customerService.createCustomer(customer);
    }

    @PutMapping("/edit-customer/{id}")
    public Customer updateCustomer(@RequestBody CustomerDetailedDTO customer, @PathVariable long id) {
        return this.customerService.updateCustomer(customer, id);
    }

    @DeleteMapping("/{id}")
    public void deleteCustomer(@PathVariable long id) {
        this.customerService.deleteCustomer(id);
    }


}
