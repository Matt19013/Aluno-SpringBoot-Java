
package com.example.demo.controller;

import com.example.demo.dto.AlunoDTO;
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
    private List<AlunoDTO> buscarAlunos(){
        return alunoService.FindAllAlunos();
    }

    @GetMapping("/{id}")
    private ResponseEntity<AlunoDTO> buscarAlunoPorId(@PathVariable Long id){
        return alunoService.FindAlunosbyID(id)
                .map(aluno -> new ResponseEntity<>(aluno, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PostMapping
    private AlunoDTO criarAluno(@RequestBody Aluno aluno){
        return alunoService.saveAluno(aluno);
    }

    @DeleteMapping("/{id}")
    private ResponseEntity<Void> excluirAluno(@PathVariable Long id){
        alunoService.DeleteAluno(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping("/{id}")
    private AlunoDTO atualizarAluno(@PathVariable Long id, @RequestBody Aluno aluno){
        return alunoService.UpdateAluno(id, aluno);
    }

}

//package com.example.demo.controller;
//import com.example.demo.dto.AlunoDTO;
//import com.example.demo.entity.Aluno;
//import com.example.demo.service.AlunoService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.net.URI;
//import java.util.List;
//
//@RestController
//@RequestMapping("aluno")
//public class AlunoController {
//
//    @Autowired
//    private AlunoService alunoService;
//
//    @GetMapping
//    public ResponseEntity<List<AlunoDTO>> ListarTodos(){
//        List<AlunoDTO> lista = alunoService.FindAllAlunos();
//        return ResponseEntity.ok(lista);
//    }
//
//
//
//    @GetMapping
//    public ResponseEntity<AlunoDTO> BuscarPorID(@PathVariable Long id){
//        return alunoService.FindAlunosbyID(id)
//                .map(ResponseEntity::ok)
//                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
//    }
//
//
//
//    @PostMapping
//    public ResponseEntity<AlunoDTO> CriarAlunoDT(@RequestBody Aluno aluno){
//        AlunoDTO criado = alunoService.saveAluno(aluno);
//        URI location = URI.create("/aluno" + criado.getId());
//        return ResponseEntity.created(location).body(criado);
//    }
//
//
//
//    @DeleteMapping
//    public ResponseEntity<Void> ExcluirAlunoDT(@PathVariable Long id){
//        alunoService.DeleteAluno(id);
//        return ResponseEntity.noContent().build();
//    }
//
//
//
//    @PutMapping
//    public ResponseEntity<AlunoDTO> AtualizarAluno(@PathVariable Long id , @RequestBody Aluno aluno){
//        AlunoDTO atualizado = alunoService.UpdateAluno(id,aluno);
//        return ResponseEntity.ok(atualizado);
//    }
//
//}
//