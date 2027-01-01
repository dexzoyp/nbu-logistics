package org.example.web.api;


import lombok.RequiredArgsConstructor;
import org.example.dto.OfficeDTO;
import org.example.dto.OfficeDetailedDTO;
import org.example.service.OfficeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/admin/offices")
public class OfficeApiController {

    private final OfficeService officeService;

    @GetMapping
    public List<OfficeDTO> getOffices() {
        return this.officeService.getOffices();
    }

    @GetMapping("/{id}")
    public OfficeDetailedDTO getOffice(@PathVariable long id) {
        return this.officeService.getOffice(id);
    }

    @PostMapping("/add-office")
    public OfficeDetailedDTO addOffice(@RequestBody OfficeDTO office) {
        return this.officeService.createOffice(office);
    }


    @PutMapping("/edit-office/{id}")
    public OfficeDetailedDTO updateCustomer(@RequestBody OfficeDetailedDTO office, @PathVariable long id) {
        return this.officeService.updateOffice(office, id);
    }

    @DeleteMapping("/{id}")
    public void deleteOffice(@PathVariable long id) {
        this.officeService.deleteOffice(id);
    }


}
