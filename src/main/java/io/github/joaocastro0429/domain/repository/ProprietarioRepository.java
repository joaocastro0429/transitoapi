package io.github.joaocastro0429.domain.repository;

import io.github.joaocastro0429.domain.model.Proprietario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import javax.swing.*;
import java.util.List;
@Repository
public interface ProprietarioRepository  extends JpaRepository<Proprietario, Long> {
    List<Proprietario> findByNomeContaining(Spring nome);
}
