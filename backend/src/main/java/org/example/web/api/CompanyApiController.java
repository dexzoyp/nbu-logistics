package org.example.web.api;


import org.example.data.entity.Company;
import lombok.RequiredArgsConstructor;
import org.example.dto.CompanyDTO;
import org.example.dto.CompanyPartnerDTO;
import org.example.service.CompanyService;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/admin/company")
public class CompanyApiController {

    private final CompanyService companyService;

    @GetMapping
    public List<CompanyDTO> getCompanies() {
        return this.companyService.getCompanies();
    }

    //@GetMapping("/{id}")
    //public Company getCompany(@PathVariable long id){
    //    return this.companyService.getCompany(id);
    //}

    //@PostMapping
    //public Company createCompany(@RequestBody Company company) {
    //    return this.companyService.createCompany(company);
    //}

    //@PostMapping
    //public Company createCompanyPartner(@RequestBody Company company) {
    //    return this.companyService.createCompany(company);
    //}



    //@PutMapping("/edit-company/{id}")
    //public Company updateCompany(@RequestBody Company company, @PathVariable long id) {
    //    return this.companyService.updateCompany(company, id);
    //}




}
