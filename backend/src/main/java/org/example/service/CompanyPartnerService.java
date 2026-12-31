package org.example.service;

import org.example.data.entity.CompanyPartner;
import org.example.dto.CompanyPartnerDTO;
import org.springframework.web.bind.annotation.PathVariable;

public interface CompanyPartnerService {

    CompanyPartnerDTO addCompanyPartner(CompanyPartnerDTO partner);
    CompanyPartnerDTO updateCompanyPartner(CompanyPartnerDTO partner, long id);
    void deleteCompanyPartner(long id);
}
