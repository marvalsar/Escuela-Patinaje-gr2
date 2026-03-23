package com.escuela1.v1.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.escuela1.v1.model.EstudianteModel;
import com.escuela1.v1.repository.EstudianteRepository;


@Service
public class EstudianteService {
    @Autowired
    EstudianteRepository estudianteRepository;

    public EstudianteService(EstudianteRepository estudianteRepository) {
        this.estudianteRepository = estudianteRepository;
    }
    
    public List<EstudianteModel> getAllEstudiantes() {
        return estudianteRepository.findAll();
    }   
}
