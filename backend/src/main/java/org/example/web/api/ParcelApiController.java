package org.example.web.api;


import lombok.RequiredArgsConstructor;
import org.example.dto.OfficeDetailedDTO;
import org.example.dto.ParcelDTO;
import org.example.dto.ParcelDetailedDTO;
import org.example.dto.ParcelResponseDTO;
import org.example.service.ParcelService;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/admin/parcels")
public class ParcelApiController {

    private final ParcelService parcelService;

    @GetMapping
    public List<ParcelDTO> getParcels() {
        return this.parcelService.getParcels();
    }

    @GetMapping("/{id}")
    public ParcelResponseDTO getOffice(@PathVariable long id) {
        return this.parcelService.getParcel(id);
    }


    @PostMapping("/add-parcel")
    public ParcelDetailedDTO addOffice(@RequestBody ParcelDetailedDTO parcel) {
        return this.parcelService.createParcel(parcel);
    }


    @PutMapping("/edit-parcel/{id}")
    public ParcelDetailedDTO updateCustomer(@RequestBody ParcelDetailedDTO office, @PathVariable long id) {
        return this.parcelService.updateParcel(office, id);
    }

    @DeleteMapping("/{id}")
    public void deleteParcel(@PathVariable long id) {
        this.parcelService.deleteParcel(id);
    }


}
