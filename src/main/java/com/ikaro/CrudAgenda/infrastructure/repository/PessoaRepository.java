package com.ikaro.CrudAgenda.infrastructure.repository;

import com.ikaro.CrudAgenda.infrastructure.entity.PessoaEntity;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PessoaRepository extends JpaRepository<PessoaEntity,Long> {
    public Optional<PessoaEntity> findByEmail(String email);
    @Transactional
    public void deleteByEmail(String email);
}
