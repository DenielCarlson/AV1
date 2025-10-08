package com.facul.AV1.controller;

import com.facul.AV1.model.Funcionario;
import com.facul.AV1.model.Departamento;
import com.facul.AV1.service.FuncionarioService;
import com.facul.AV1.service.DepartamentoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@Controller
@RequestMapping("/funcionario")
public class FuncionarioController {

    @Autowired
    private FuncionarioService funcionarioService;

    @Autowired
    private DepartamentoService departamentoService;

    @GetMapping()
    public String home(Model model) {
        model.addAttribute("funcionario", new Funcionario());
        model.addAttribute("departamentos", departamentoService.findAll());
        return "cadastrar_funcionario";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Funcionario funcionario = this.funcionarioService.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Funcionário não encontrado"));

        model.addAttribute("funcionario", funcionario);
        model.addAttribute("departamentos", departamentoService.findAll()); // ← lista de departamentos

        return "atualizar_funcionario";
    }


    @GetMapping("/listar")
    public String listar(Model model) {
        model.addAttribute("funcionarios", funcionarioService.findAll());
        return "listar_funcionarios";
    }

    @PostMapping("/cadastrar")
    public String cadastrar(@ModelAttribute Funcionario funcionario) {
        funcionarioService.save(funcionario);
        return "redirect:/funcionario/listar";
    }

    @PostMapping("/editar")
    public String atualizar(@ModelAttribute Funcionario funcionario){

        this.funcionarioService.save(funcionario);

        return "redirect:/funcionario/listar";
    }

    @PostMapping("/deletar/{id}")
    public String deletar(@PathVariable Long id){

        this.funcionarioService.deleteById(id);

        return "redirect:/funcionario/listar";
    }
}
