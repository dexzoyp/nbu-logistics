package org.example.data.repo;

import org.example.data.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;


public interface CustomerRepository extends JpaRepository<Customer, Long> {

    //List<Company> findByName(String name);
}
