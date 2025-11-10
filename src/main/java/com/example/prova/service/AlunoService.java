package com.example.prova.service;

import com.example.prova.model.Aluno;
import com.example.prova.repository.AlunoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AlunoService {

    @Autowired
    private AlunoRepository alunoRepository;

    public Aluno salvar(Aluno aluno){
        return alunoRepository.save(aluno);
    }

    public List<Aluno> buscarTodos() {
        return alunoRepository.findAll();
    }

    public Aluno buscarPorId(Long id) {
        return alunoRepository.findById(id).get();
    }

    public Aluno atualizar(Long id, Aluno aluno) {
        Optional<Aluno> alunoOptional = alunoRepository.findById(id);

        if(alunoOptional.isPresent()){
            Aluno alunoExistente = alunoOptional.get();

            alunoExistente.setNome(aluno.getNome());
            alunoExistente.setMatricula(aluno.getMatricula());
            alunoExistente.setStatus(aluno.getStatus());

            return alunoRepository.save(alunoExistente);
        }else{
            throw new RuntimeException("Aluno não encontrado");

        }
    }
    public void deletar(Long id){
        alunoRepository.deleteById(id);
    }
}
