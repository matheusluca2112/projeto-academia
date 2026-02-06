package com.academia;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping; // IMPORT QUE FALTAVA

@Controller
public class AcademiaController {

    @Autowired
    private AlunoRepository alunoRepository;

    @GetMapping("/")
    public String home() {
        return "ACADEMIA";
    }

    @PostMapping("/salvar-aluno")
    public String salvar(Aluno aluno) {
        alunoRepository.save(aluno);
        return "redirect:/";
    }

    @GetMapping("/alunos") 
    public String listarAlunos(Model model) {
        model.addAttribute("alunos", alunoRepository.findAll());
        return "lista-alunos";
    }

    // BOTÃO DE EXCLUIR CORRIGIDO
    @PostMapping("/excluir-aluno/{id}")
    public String excluir(@PathVariable Long id) {
        alunoRepository.deleteById(id);
        return "redirect:/alunos";
    }
}