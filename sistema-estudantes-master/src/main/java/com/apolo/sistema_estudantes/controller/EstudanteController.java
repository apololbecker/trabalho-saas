package com.apolo.sistema_estudantes.controller;

import com.apolo.sistema_estudantes.model.Estudante;
import com.apolo.sistema_estudantes.service.EstudanteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/estudantes")
public class EstudanteController {

    private final EstudanteService estudanteService;

    public EstudanteController(EstudanteService estudanteService) {
        this.estudanteService = estudanteService;
    }


    @GetMapping("/{matricula}")
    public Estudante buscarEstudante(@PathVariable String matricula) {
        return estudanteService.buscarPorMatricula(matricula);
    }


    @GetMapping("/curso/{curso}")
    public List<Estudante> buscarPorCurso(@PathVariable String curso) {
        return estudanteService.buscarPorCurso(curso);
    }
}