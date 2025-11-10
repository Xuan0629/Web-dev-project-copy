package com.finalproject.hotelmanagementsystem.service;

import com.finalproject.hotelmanagementsystem.repository.ProvidedServiceRepository;
import com.finalproject.hotelmanagementsystem.model.ProvidedService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProvidedServiceService {

    private final ProvidedServiceRepository providedServiceRepository;

    @Autowired
    public ProvidedServiceService(ProvidedServiceRepository providedServiceRepository) {
        this.providedServiceRepository = providedServiceRepository;
    }

    public List<ProvidedService> findAll() {
        return providedServiceRepository.findAll();
    }

    public ProvidedService findById(Long id) {
        return providedServiceRepository.findById(id).orElse(null);
    }

    public void save(ProvidedService providedService) {
        providedServiceRepository.save(providedService);
    }

    public void deleteById(Long id) {
        providedServiceRepository.deleteById(id);
    }
}
