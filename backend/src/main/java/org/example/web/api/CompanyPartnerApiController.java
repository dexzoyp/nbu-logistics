package org.example.web.api;

import org.example.data.entity.Company;
import lombok.RequiredArgsConstructor;
import org.example.data.entity.CompanyPartner;
import org.example.dto.CompanyDTO;
import org.example.dto.CompanyPartnerDTO;
import org.example.service.CompanyService;
import org.example.service.CompanyPartnerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/admin/company")
public class CompanyPartnerApiController {

    private final CompanyPartnerService companyPartnerService;

    @PostMapping("/add-partner")
    public CompanyPartnerDTO addCompanyPartner(@RequestBody CompanyPartnerDTO partner) {
        return this.companyPartnerService.addCompanyPartner(partner);
    }

    @PutMapping("/edit-partner/{id}")
    public CompanyPartnerDTO updateCompanyPartner(@RequestBody CompanyPartnerDTO partner, @PathVariable long id) {
        return this.companyPartnerService.updateCompanyPartner(partner, id);
    }

    @DeleteMapping("/partners/{id}")
    public void deleteCompanyPartner(@PathVariable long id) {
        this.companyPartnerService.deleteCompanyPartner(id);
    }
}
