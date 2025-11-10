package com.example.prova.controller;

import com.example.prova.model.Aluno;
import com.example.prova.service.AlunoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path="aluno")
public class AlunoController {
    @Autowired
    private AlunoService alunoService;

    @PostMapping
    public Aluno salvar(@RequestBody Aluno aluno){
        return alunoService.salvar(aluno);
    }
    @GetMapping
    public List<Aluno> buscarTodos(){
        return alunoService.buscarTodos();
    }
    @GetMapping("/{id}")
    public Aluno buscarPorId(@PathVariable Long id){
        return alunoService.buscarPorId(id);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id){
        alunoService.deletar(id);
    }
    @PutMapping
    public Aluno atualizar(@PathVariable Long id, @RequestBody Aluno alunoAtualizado){
        return alunoService.atualizar(id, alunoAtualizado);
    }
}
