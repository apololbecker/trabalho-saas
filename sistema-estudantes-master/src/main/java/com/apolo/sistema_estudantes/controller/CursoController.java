
package com.apolo.sistema_estudantes.controller;

import com.apolo.sistema_estudantes.service.CursoService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/cursos")
public class CursoController {

    private final CursoService cursoService;

    public CursoController(CursoService cursoService) {
        this.cursoService = cursoService;
    }

    @GetMapping
    public Map<Integer, String> listarCursos() {
        return cursoService.listarCursos();
    }

    @GetMapping("/{id}")
    public String buscarCurso(@PathVariable Integer id) {
        return cursoService.buscarCursoPorId(id);
    }
}
