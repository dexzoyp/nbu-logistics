package org.example.service;

import org.example.dto.ParcelResponseDTO;
import org.example.dto.ParcelDTO;
import org.example.dto.ParcelDetailedDTO;


import java.util.List;

public interface ParcelService {

    List<ParcelDTO> getParcels();
    ParcelResponseDTO getParcel(long id);
    ParcelDetailedDTO createParcel(ParcelDetailedDTO parcel);
    ParcelDetailedDTO updateParcel(ParcelDetailedDTO parcel, long id);
    void deleteParcel(long id);
}
