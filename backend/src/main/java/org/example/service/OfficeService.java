package org.example.service;


import org.example.dto.OfficeDTO;
import org.example.dto.OfficeDetailedDTO;

import java.util.List;

public interface OfficeService {

    List<OfficeDTO> getOffices();
    OfficeDetailedDTO getOffice(long id);
    OfficeDetailedDTO createOffice(OfficeDTO office);
    OfficeDetailedDTO updateOffice(OfficeDetailedDTO customer, long id);
    void deleteOffice(long id);
}
