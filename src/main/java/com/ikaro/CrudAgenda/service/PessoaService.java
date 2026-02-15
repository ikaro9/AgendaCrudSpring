package com.ikaro.CrudAgenda.service;

import com.ikaro.CrudAgenda.infrastructure.entity.PessoaEntity;
import com.ikaro.CrudAgenda.infrastructure.repository.PessoaRepository;
import org.springframework.stereotype.Service;

@Service
public class PessoaService {
    private final PessoaRepository pessoaRepository;

    public PessoaService(PessoaRepository pessoaRepository) {
        this.pessoaRepository = pessoaRepository;
    }
    public void inserir(PessoaEntity pessoaEntity){
        pessoaRepository.saveAndFlush(pessoaEntity);
    }
    public PessoaEntity buscarPorEmail(String email){
        return pessoaRepository.findByEmail(email).orElseThrow(
                () -> new RuntimeException("Contato não encontrado.")
        );
    }
    public void deletar(String email){
        pessoaRepository.deleteByEmail(email);
    }
    public void atualizar(String email, PessoaEntity atualizacoes){
        PessoaEntity atualizar = buscarPorEmail(email);
        PessoaEntity atualizado = PessoaEntity.builder()
                .email(atualizar.getEmail())
                .nome(atualizacoes.getNome()!=null ? atualizacoes.getNome() : atualizar.getNome())
                .telefone(atualizacoes.getTelefone()!=null ? atualizacoes.getTelefone() : atualizar.getTelefone())
                .endereco(atualizacoes.getEndereco()!=null ? atualizacoes.getEndereco() : atualizar.getEndereco())
                .id(atualizar.getId()).build();
        pessoaRepository.save(atualizado);
    }
}
