package com.example.prova.controller;

import com.example.prova.model.Curso;
import com.example.prova.service.CursoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path="/curso")
public class CursoController {

    @Autowired
    private CursoService cursoService;

    @PostMapping
    public Curso salvar(@RequestBody Curso curso) {
        return cursoService.salvar(curso);
    }

    @GetMapping
    public List<Curso> buscarTodos(){
        return cursoService.buscarTodos();
    }

    @GetMapping("/{id}")
    public Curso buscarPorId(@PathVariable Long id){
        return cursoService.buscarPorId(id);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id){
        cursoService.deletar(id);
    }
    @PutMapping
    public Curso atualizar(@PathVariable Long id, @RequestBody Curso cursoAtualizado){
        return cursoService.atualizar(id, cursoAtualizado);
    }
}
