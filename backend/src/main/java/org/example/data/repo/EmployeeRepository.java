package org.example.data.repo;

import org.example.data.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;



public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    //List<Company> findByName(String name);
}
