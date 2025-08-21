package com.example.demo.service;

import com.example.demo.dto.AlunoDTO;
import com.example.demo.entity.Aluno;
import com.example.demo.repository.AlunoRepository;
import jakarta.persistence.Id;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AlunoService {

    @Autowired
    private AlunoRepository alunoRepository;

    private List<Aluno> FindAllAlunos() {
        return alunoRepository.findAll();
    }

    private Optional<Aluno> FindAlunosbyID(Long id) {
        return alunoRepository.findById(id);
    }
    private Aluno SaveAluno(Aluno aluno){
        return alunoRepository.save(aluno);
    }
    private void DeleteAluno(Long id){
        alunoRepository.deleteById(id);
    }
    private Aluno UpdateAluno(Long id,Aluno UpdateAluno){
        return alunoRepository.findById(id)
        .map(aluno -> {
            aluno.setNome(UpdateAluno.getNome());
            aluno.setEmail(UpdateAluno.getEmail());
            aluno.setDataNascimento(UpdateAluno.getDataNascimento());
            aluno.setSenha(UpdateAluno.getSenha());
            return alunoRepository.save(aluno);
        }).orElseThrow(() -> new RuntimeException("Aluno não existe"));
    }
}