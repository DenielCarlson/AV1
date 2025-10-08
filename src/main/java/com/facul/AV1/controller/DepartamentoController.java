package com.facul.AV1.controller;

import com.facul.AV1.model.Departamento;
import com.facul.AV1.service.DepartamentoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/departamento")
public class DepartamentoController {

    @Autowired
    private DepartamentoService service;

    public DepartamentoController(){
    }

    @GetMapping()
    public String home(Model model) {
        model.addAttribute("departamento", new Departamento());
        return "cadastrar_departamento";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Departamento departamento = service.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Departamento não encontrado"));
        model.addAttribute("departamento", departamento);
        return "atualizar_departamento";
    }

    @GetMapping("/listar")
    public String listar(Model model){
        List<Departamento> departamentos = service.findAll();

        model.addAttribute("departamentos", departamentos);

        return "listar_departamentos";
    }

    @PostMapping("/cadastrar")
    public String cadastrar(@ModelAttribute Departamento departamento){

        this.service.save(departamento);

        return "redirect:/departamento/listar";
    }

    @PostMapping("/editar")
    public String atualizar(@ModelAttribute Departamento departamento){

        this.service.save(departamento);

        return "redirect:/departamento/listar";
    }

    @PostMapping("/deletar/{id}")
    public String deletar(@PathVariable Long id){

        this.service.deleteById(id);

        return "redirect:/departamento/listar";
    }
}
