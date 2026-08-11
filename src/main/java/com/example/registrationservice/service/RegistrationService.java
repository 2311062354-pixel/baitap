package com.example.registrationservice.service;

import com.example.registrationservice.dto.RegistrationDTO;

import java.util.List;

public interface RegistrationService {

    RegistrationDTO create(RegistrationDTO dto);

    List<RegistrationDTO> getAll();

    RegistrationDTO getById(Long id);

    void delete(Long id);
}