package com.example.crud_spring2932.repository;

import com.example.crud_spring2932.model.Pessoa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface pessoaRepository extends JpaRepository<Pessoa, Long>
{

}
