package com.example.prova.service;

import com.example.prova.model.Aluno;
import com.example.prova.model.Curso;
import com.example.prova.repository.AlunoRepository;
import com.example.prova.repository.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CursoService {

    @Autowired
    private CursoRepository cursoRepository;
    public Curso salvar(Curso curso){
        return cursoRepository.save(curso);
    }
    public List<Curso> buscarTodos() {
        return cursoRepository.findAll();
    }
    public Curso buscarPorId(Long id) {
        return cursoRepository.findById(id).get();
    }

    public Curso atualizar(Long id, Curso curso) {
        Optional<Curso> cursoOptional = cursoRepository.findById(id);

        if(cursoOptional.isPresent()){
            Curso cursoExistente = cursoOptional.get();

            cursoExistente.setNome(curso.getNome());
            cursoExistente.setCargaHoraria(curso.getCargaHoraria());
            cursoExistente.setAlunos(curso.getAlunos());

            return cursoRepository.save(cursoExistente);
        }else{
            throw new RuntimeException("Curso não encontrado");
        }
    }
    public void deletar(Long id){
        cursoRepository.deleteById(id);
    }
}
