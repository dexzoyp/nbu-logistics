package org.example.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.data.entity.Company;
import org.example.data.entity.CompanyPartner;
import org.example.data.repo.CompanyPartnerRepository;
import org.example.data.repo.CompanyRepository;
import org.example.dto.CompanyPartnerDTO;
import org.example.service.CompanyPartnerService;
import org.example.service.CompanyService;
import org.example.data.repo.CompanyRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CompanyPartnerServiceImpl implements CompanyPartnerService {
    private final CompanyRepository companyRepository;
    private final CompanyPartnerRepository companyPartnerRepository;


    @Override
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

   /* @Override
    public CompanyPartner updateCompanyPartner(CompanyPartner partner, long partner_id) {
        Company company = this.companyRepository.findById(.getCompanyId())
                .orElseThrow(() -> new RuntimeException("Company not found"));
        CompanyPartner com = this.companyPartnerRepository.findById(partner.getId())
                .map(p1 -> {
                    p1.setName(partner.getName());
                    p1.setEmail(partner.getEmail());
                    p1.setPhone(partner.getPhone());
                    return this.companyPartnerRepository.save(p1);
                }).orElseGet(()->
                        this.companyPartnerRepository.save(partner)
                );
        return com;
    }
*/
    @Override
    public CompanyPartnerDTO updateCompanyPartner(CompanyPartnerDTO partner, long partner_id) {

        CompanyPartner existingPartner = this.companyPartnerRepository.findById(partner_id)
                .orElseThrow(() -> new RuntimeException("Partner not found"));

        Company company = this.companyRepository.findById(partner.getCompanyId())
                .orElseThrow(() -> new RuntimeException("Company not found"));

        existingPartner.setName(partner.getName());
        existingPartner.setEmail(partner.getEmail());
        existingPartner.setPhone(partner.getPhone());
        existingPartner.setCompany(company);

        CompanyPartner saved = this.companyPartnerRepository.save(existingPartner);

        CompanyPartnerDTO response = new CompanyPartnerDTO();
        response.setCompanyId(saved.getCompany().getId());
        response.setName(saved.getName());
        response.setEmail(saved.getEmail());
        response.setPhone(saved.getPhone());

        return response;
    }

    @Override
    public void deleteCompanyPartner(long id) {
        CompanyPartner partner = this.companyPartnerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Partner not found"));

        this.companyPartnerRepository.delete(partner);
    }


}
