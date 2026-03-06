package com.apolo.sistema_estudantes.service;

import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;

@Service
public class CursoService {

    private Map<Integer, String> cursos = new HashMap<>();

    public CursoService() {
        cursos.put(1, "Engenharia de Software");
        cursos.put(2, "Ciência da Computação");
        cursos.put(3, "Sistemas de Informação");
        cursos.put(4, "Análise e Desenvolvimento de Sistemas");
        cursos.put(5, "Banco de Dados");
    }

    public Map<Integer, String> listarCursos() {
        return cursos;
    }

    public String buscarCursoPorId(Integer id) {
        return cursos.get(id);
    }
}
