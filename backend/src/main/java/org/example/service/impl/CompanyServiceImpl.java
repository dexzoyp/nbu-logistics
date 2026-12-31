package org.example.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.data.entity.Company;
import org.example.data.entity.CompanyPartner;
import org.example.data.repo.CompanyPartnerRepository;
import org.example.data.repo.CompanyRepository;
import org.example.dto.CompanyDTO;
import org.example.dto.CompanyPartnerDTO;
import org.example.service.CompanyService;
import org.example.util.MapperUtil;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CompanyServiceImpl implements CompanyService {

    private final CompanyRepository companyRepository;

    private final MapperUtil mapperUtil;

    @Override
    public List<CompanyDTO> getCompanies() {
        return this.mapperUtil
                        .mapList(this.companyRepository.findAll(), CompanyDTO.class);
    }

    @Override
    public Company getCompany(long id) {
        return this.companyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Company with id=" + id + " not found!" ));
    }
    /*@Override
    public CompanyPartnerDTO addCompanyPartner(CompanyPartnerDTO dto) {
        Company company = this.companyRepository.findById(dto.getCompanyId())
                .orElseThrow(() -> new RuntimeException("Company not found"));

        CompanyPartner partner = new CompanyPartner();

        partner.setName(dto.getName());
        partner.setEmail(dto.getEmail());
        partner.setPhone(dto.getPhone());
        partner.setCompany(company);

        CompanyPartner saved = this.companyPartnerRepository.save(partner);

        CompanyPartnerDTO response = new CompanyPartnerDTO();

        //response.setId(saved.getId());
        response.setCompanyId(saved.getCompany().getId());
        response.setName(saved.getName());
        response.setEmail(saved.getEmail());
        response.setPhone(saved.getPhone());

        return response;
    }
*/
    /*@Override
    public Company createCompany(Company company) {
        return this.companyRepository.save(company);
    }*/


    @Override
    public Company updateCompany(Company company, long id) {
        return this.companyRepository.findById(id)
                .map(company1 -> {
                    company1.setName(company.getName());
                    company1.setAddress(company.getAddress());
                    company1.setEmail(company.getEmail());
                    return this.companyRepository.save(company1);
                }).orElseGet(()->
                        this.companyRepository.save(company)
                );
    }

    @Override
    public void deleteCompany(long id) {
        this.companyRepository.deleteById(id);
    }
}
