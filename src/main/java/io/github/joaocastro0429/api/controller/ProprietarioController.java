package io.github.joaocastro0429.api.controller;

import io.github.joaocastro0429.domain.model.Proprietario;
import io.github.joaocastro0429.domain.repository.ProprietarioRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;
@AllArgsConstructor
@RestController
@RequestMapping("/proprietarios")
public class ProprietarioController {
    //@PersistenceContext
    //private EntityManager manager;

    private final ProprietarioRepository proprietarioRepository;
    @GetMapping
    public List<Proprietario> getProprietario(){

        return proprietarioRepository.findAll();
    }

    @GetMapping("{proprietarioId}")
    public ResponseEntity<Proprietario> buscar(@PathVariable Long proprietarioId) {
        return proprietarioRepository.findById(proprietarioId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Proprietario adcionar(@Valid @RequestBody Proprietario proprietario){
        return proprietarioRepository.save(proprietario);
    }


    @PutMapping("/{proprietarioId}")
    public ResponseEntity<Proprietario> atualizar(@RequestBody Proprietario proprietario, @PathVariable Long proprietarioId) {
        if (!proprietarioRepository.existsById(proprietarioId)) {
            return ResponseEntity.notFound().build();
        }

        proprietario.setId(proprietarioId);
        Proprietario proprietarioAtualizado = proprietarioRepository.save(proprietario);

        return ResponseEntity.ok(proprietarioAtualizado);
    }


    @DeleteMapping("/{proprietarioId}")
    public ResponseEntity<Void> remover(@PathVariable Long proprietarioId) {
        if (!proprietarioRepository.existsById(proprietarioId)) {
            return ResponseEntity.notFound().build();
        }

        proprietarioRepository.deleteById(proprietarioId);
        return ResponseEntity.noContent().build();
    }


}



