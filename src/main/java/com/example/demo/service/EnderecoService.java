package com.example.demo.service;

import com.example.demo.entity.Endereco;
import com.example.demo.repository.EnderecoRepository;
import jakarta.persistence.Id;

import java.util.List;
import java.util.Optional;

public class EnderecoService {

    private EnderecoRepository enderecoRepository;

    public List<Endereco> FindAllEnd() {
        return enderecoRepository.findAll();
    }
    public Optional<Endereco> FindbyIDEnd(Long id){
        return  enderecoRepository.findById(id);
    }
    public Endereco saveEndereco(Endereco endereco){
        return  enderecoRepository.save(endereco);
    }
    public Endereco UpdateEnderecobyID(Long id, Endereco endereco ){
        return enderecoRepository.findById(id)
                .map(e -> {
                    e.setLogadouro(endereco.getLogadouro());
                    e.setNumero(endereco.getNumero());
                    e.setComplemento(endereco.getComplemento());
                    e.setCep(endereco.getCep());

                    return enderecoRepository.save(e);
                })
                .orElseThrow(() -> new RuntimeException("Endereço não Encontrado!!"));
    }

    public void DeleteEndereco(Long id){
        enderecoRepository.deleteById(id);
    }
}
