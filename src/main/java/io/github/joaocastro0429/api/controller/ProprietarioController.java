package io.github.joaocastro0429.api.controller;

import io.github.joaocastro0429.domain.model.Proprietario;
import io.github.joaocastro0429.domain.repository.ProprietarioRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;
@AllArgsConstructor
@RestController
@RequestMapping("/proprietarios")
public class ProprietarioController {
    //@PersistenceContext
    //private EntityManager manager;

    private final ProprietarioRepository proprietarioRepository;
    @GetMapping("/proprietarios")
    public List<Proprietario> getProprietario(){

        return proprietarioRepository.findAll();
    }

    @GetMapping("{proprietarioId}")
    public ResponseEntity<Proprietario> buscar(@PathVariable Long proprietarioId) {
        return proprietarioRepository.findById(proprietarioId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


}
