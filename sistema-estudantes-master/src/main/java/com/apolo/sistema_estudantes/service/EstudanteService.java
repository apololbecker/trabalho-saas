package com.apolo.sistema_estudantes.service;

import com.apolo.sistema_estudantes.model.Estudante;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class EstudanteService {

    private Map<String, Estudante> estudantes = new HashMap<>();

    public EstudanteService() {
        estudantes.put("2024001", new Estudante("2024001", "Ana Silva", "Engenharia de Software", 3));
        estudantes.put("2024002", new Estudante("2024002", "Carlos Souza", "Ciência da Computação", 2));
        estudantes.put("2024003", new Estudante("2024003", "Mariana Lima", "Sistemas de Informação", 1));
    }

    public Estudante buscarPorMatricula(String matricula) {
        return estudantes.get(matricula);
    }

    public Map<String, Estudante> listarEstudantes() {
        return estudantes;
    }
    public java.util.List<Estudante> buscarPorCurso(String curso) {
        return estudantes.values()
                .stream()
                .filter(estudante -> estudante.getCurso().equalsIgnoreCase(curso))
                .toList();
    }

}

