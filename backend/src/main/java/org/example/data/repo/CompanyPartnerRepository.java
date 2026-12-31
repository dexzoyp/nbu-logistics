package org.example.data.repo;


import org.example.data.entity.CompanyPartner;
import org.example.dto.CompanyPartnerDTO;
import org.springframework.data.jpa.repository.JpaRepository;



public interface CompanyPartnerRepository extends JpaRepository<CompanyPartner, Long> {

    //List<Company> findByName(String name);
}
