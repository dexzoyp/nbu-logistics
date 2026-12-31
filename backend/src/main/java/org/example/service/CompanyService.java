package org.example.service;

import org.example.data.entity.Company;
import org.example.dto.CompanyDTO;
import org.example.dto.CompanyPartnerDTO;

import java.util.List;

public interface CompanyService {

    List<CompanyDTO> getCompanies();

    Company getCompany(long id);

    //Company createCompany(Company company);

    Company updateCompany(Company company, long id);



    void deleteCompany(long id);

}
