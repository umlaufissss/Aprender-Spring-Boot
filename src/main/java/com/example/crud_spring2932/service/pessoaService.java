package com.example.crud_spring2932.service;

import com.example.crud_spring2932.model.Pessoa;
import com.example.crud_spring2932.repository.pessoaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class pessoaService
{
    private final pessoaRepository repository;

    public List<Pessoa> listar()
    {
        return repository.findAll();
    }

    public Pessoa buscarPorId(Long id)
    {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pessoa não encontrada."));
    }

    public Pessoa salvar(Pessoa pessoa)
    {
        return repository.save(pessoa);
    }

    public Pessoa atualizar(Long id,Pessoa dados)
    {
        Pessoa pessoa = buscarPorId(id);

        pessoa.setNome(dados.getNome());
        pessoa.setIdade(dados.getIdade());

        return repository.save(pessoa);
    }

    public void delete(Long id)
    {
        repository.deleteById(id);
    }
}
