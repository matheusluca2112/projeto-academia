package com.academia;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AlunoRepository extends JpaRepository<Aluno, Long> {
    // Aqui o Spring Boot já cria sozinho os comandos de Salvar, Deletar e Buscar!
}