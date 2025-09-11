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

    public List<AlunoDTO> FindAllAlunos() {
        return alunoRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    public Optional<AlunoDTO> FindAlunosbyID(Long id) {
        return alunoRepository.findById(id)
                .map(this::toDTO);
    }

    public AlunoDTO saveAluno(Aluno aluno) {
        Aluno salvo = alunoRepository.save(aluno);
        return toDTO(salvo);
    }

    public void DeleteAluno(Long id) {
        alunoRepository.deleteById(id);
    }

    public AlunoDTO UpdateAluno(Long id, Aluno UpdateAluno) {
        return alunoRepository.findById(id)
                .map(aluno -> {
                    aluno.setNome(UpdateAluno.getNome());
                    aluno.setEmail(UpdateAluno.getEmail());
                    aluno.setDataNascimento(UpdateAluno.getDataNascimento());
                    aluno.setSenha(UpdateAluno.getSenha());

                    Aluno salvo = alunoRepository.save(aluno);
                    return toDTO(salvo);
                }).orElseThrow(() -> new RuntimeException("Aluno não existe"));
    }

    private AlunoDTO toDTO(Aluno aluno) {
        return new AlunoDTO(aluno.getId(), aluno.getNome(), aluno.getEmail(), aluno.getEndereco());
    }
}
//
//    }    public AlunoDTO criarAlunoDTO(AlunoDTO dto){
//        Aluno salvo = alunoRepository.save(toEntity(dto));
//    return toDTO(salvo);
//    }
//    public AlunoDTO BuscarPorIDDTO(long id){
//        return alunoRepository.findById(id)
//                .map(this::toDTO)
//                .orElse(null);
//   }
//
//}