package com.facul.AV1.service;

import com.facul.AV1.model.Departamento;
import com.facul.AV1.repository.DepartamentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DepartamentoService {

    @Autowired
    private DepartamentoRepository repository;

    public void save(Departamento departamento) {
        repository.save(departamento);
    }

    public List<Departamento> findAll() {
        return repository.findAll();
    }

    public Optional<Departamento> findById(Long id) {
        return repository.findById(id);
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}
