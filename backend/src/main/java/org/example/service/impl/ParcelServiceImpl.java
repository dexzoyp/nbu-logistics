package org.example.service.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.data.entity.*;
import org.example.data.repo.*;
import org.example.dto.*;
import org.example.service.OfficeService;
import org.example.service.ParcelService;
import org.example.util.MapperUtil;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class ParcelServiceImpl implements ParcelService {

    private final ParcelRepository parcelRepository;
    private final CustomerRepository customerRepository;
    private final EmployeeRepository employeeRepository;

    private final MapperUtil mapperUtil;

    @Override
    public List<ParcelDTO> getParcels() {
        return this.mapperUtil
                .mapList(this.parcelRepository.findAll(), ParcelDTO.class);
    }


    @Override
    public ParcelResponseDTO getParcel(long id) {

        Parcel found = this.parcelRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Parcel not found"));

        ParcelResponseDTO parcel = new ParcelResponseDTO();


        parcel.setWeight(found.getWeight());
        parcel.setPrice(found.getPrice());
        parcel.setPickupType(found.getPickupType());
        parcel.setDeliveryType(found.getDeliveryType());
        parcel.setPickupAddress(found.getPickupAddress());
        parcel.setDeliveryAddress(found.getDeliveryAddress());
        parcel.setRegistrationDate(found.getRegistrationDate());
        parcel.setStatus(found.getStatus());

        parcel.setSender(found.getSender().getFirstName() + " " + found.getSender().getLastName());

        parcel.setRecipient(found.getRecipient().getFirstName() + " " + found.getRecipient().getLastName());

        parcel.setRegisteredBy(found.getRegisteredBy().getFirstName() + " " + found.getRegisteredBy().getLastName());

        return parcel;
    }


    @Override
    @Transactional
    public ParcelDetailedDTO createParcel(ParcelDetailedDTO dto) {

        Customer sender = customerRepository.findById(dto.getSenderId())
                .orElseThrow(() -> new RuntimeException("Sender not found"));

        Customer recipient = customerRepository.findById(dto.getRecipientId())
                .orElseThrow(() -> new RuntimeException("Recipient not found"));

        Employee registrator = employeeRepository.findById(dto.getRegistratorId())
                .orElseThrow(() -> new RuntimeException("Registrator not found"));


        Parcel parcel = new Parcel();

        parcel.setSender(sender);
        parcel.setRecipient(recipient);
        parcel.setRegisteredBy(registrator);
        parcel.setWeight(dto.getWeight());
        parcel.setPrice(dto.getPrice());
        parcel.setPickupType(dto.getPickupType());
        parcel.setDeliveryType(dto.getDeliveryType());
        parcel.setPickupAddress(dto.getPickupAddress());
        parcel.setDeliveryAddress(dto.getDeliveryAddress());
        parcel.setRegistrationDate(dto.getRegistrationDate());
        parcel.setStatus(dto.getStatus());


        Parcel saved = parcelRepository.save(parcel);

        return mapperUtil.map(saved, ParcelDetailedDTO.class);
    }


    @Override
    @Transactional
    public ParcelDetailedDTO updateParcel(ParcelDetailedDTO dto, long id) {

        Parcel parcel = this.parcelRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Parcel not found"));

        Customer sender = customerRepository.findById(dto.getSenderId())
                .orElseThrow(() -> new RuntimeException("Sender not found"));

        Customer recipient = customerRepository.findById(dto.getRecipientId())
                .orElseThrow(() -> new RuntimeException("Recipient not found"));

        Employee registrator = employeeRepository.findById(dto.getRegistratorId())
                .orElseThrow(() -> new RuntimeException("Registrator not found"));

        parcel.setSender(sender);
        parcel.setRecipient(recipient);
        parcel.setRegisteredBy(registrator);

        parcel.setWeight(dto.getWeight());
        parcel.setPrice(dto.getPrice());
        parcel.setPickupType(dto.getPickupType());
        parcel.setDeliveryType(dto.getDeliveryType());
        parcel.setPickupAddress(dto.getPickupAddress());
        parcel.setDeliveryAddress(dto.getDeliveryAddress());
        parcel.setRegistrationDate(dto.getRegistrationDate());
        parcel.setStatus(dto.getStatus());

        Parcel saved = parcelRepository.save(parcel);

        return mapperUtil.map(saved, ParcelDetailedDTO.class);
    }

    @Override
    public void deleteParcel(long id) {

        Parcel parcel = this.parcelRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Parcel not found"));

        this.parcelRepository.delete(parcel);
    }

}
