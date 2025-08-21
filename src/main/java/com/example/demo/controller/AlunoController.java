package com.example.demo.controller;


import com.example.demo.entity.Aluno;
import com.example.demo.service.AlunoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("aluno")
public class AlunoController {

    @Autowired
    private AlunoService alunoService;

    @GetMapping
    private List<Aluno> BuscarAlunos(){
        return alunoService.FindAllAlunos();
    }
    @GetMapping("/{id}")
    private ResponseEntity<Aluno> BuscarAlunoPorID(@PathVariable Long id){
        return alunoService.FindAlunosbyID(id)
                .map(aluno -> new ResponseEntity<>(aluno, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    @PostMapping
    private Aluno CriarAluno(@RequestBody Aluno aluno){
        return alunoService.saveAluno(aluno);

    }
    @DeleteMapping
    private ResponseEntity<Void> ExcluirAluno(@PathVariable Long id){
        alunoService.DeleteAluno(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    @PutMapping("/{id}")
    private Aluno AtualizarAluno(@PathVariable Long id, @RequestBody Aluno aluno ){
        return alunoService.UpdateAluno(id, aluno);
    }
}

