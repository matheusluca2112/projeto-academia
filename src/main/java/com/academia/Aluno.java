package com.academia;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Column;

@Entity 
public class Aluno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; 

    private String nome;
    private String cpf;
    private String telefone;
    private String plano; 
    
    // O campo da data fica aqui com os outros atributos
    private LocalDateTime dataMatricula = LocalDateTime.now();

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public String getPlano() { return plano; }
    public void setPlano(String plano) { this.plano = plano; }

    // Método para formatar a data que você vai usar no HTML
    public String getDataFormatada() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        return dataMatricula.format(formato);
    }// No Aluno.java, mude a linha do CPF para:
@Column(unique = true, nullable = false)
private String cpf;
}