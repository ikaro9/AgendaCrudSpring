package com.ikaro.CrudAgenda.controller;

import com.ikaro.CrudAgenda.infrastructure.entity.PessoaEntity;
import com.ikaro.CrudAgenda.service.PessoaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/agenda")
public class PessoaController {
    private final PessoaService pessoaService;

    public PessoaController(PessoaService pessoaService) {
        this.pessoaService = pessoaService;
    }

    @PostMapping
    public ResponseEntity<Void> salvar(@RequestBody PessoaEntity pessoaEntity){
        pessoaService.inserir(pessoaEntity);
        return ResponseEntity.ok().build();
    }
    @GetMapping
    public ResponseEntity<PessoaEntity> buscarPorEmail(@RequestParam String email){
        return ResponseEntity.ok(pessoaService.buscarPorEmail(email));
    }
    @DeleteMapping
    public ResponseEntity<Void> deletarPorEmail(@RequestParam String email){
        pessoaService.deletar(email);
        return ResponseEntity.ok().build();
    }
    @PutMapping
    public ResponseEntity<Void> atualizar(@RequestParam String email, @RequestBody PessoaEntity pessoaEntity){
        pessoaService.atualizar(email,pessoaEntity);
        return ResponseEntity.ok().build();
    }

}
