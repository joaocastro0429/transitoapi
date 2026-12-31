package io.github.joaocastro0429.api.controller;

import io.github.joaocastro0429.domain.model.Proprietario;
import io.github.joaocastro0429.domain.repository.ProprietarioRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;
@AllArgsConstructor
@RestController
public class ProprietarioController {
    //@PersistenceContext
    //private EntityManager manager;

    private final ProprietarioRepository proprietarioRepository;
    @GetMapping("/proprietarios")
    public List<Proprietario> getProprietario(){

        return proprietarioRepository.findAll();
    }


}
