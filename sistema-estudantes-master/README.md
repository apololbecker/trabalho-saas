Sistema Estudantes:
Projeto desenvolvido como atividade individual utilizando Spring Boot, com o objetivo de criar uma API REST simples para consulta de informações de estudantes e cursos.

Endpoints Disponíveis:

Informações do Sistema:
GET /api/sistema/info.
Retorna informações básicas sobre o sistema. Exemplo:
http://localhost:8080/api/sistema/info

Listar Cursos Disponíveis: GET /api/cursos.
Retorna uma lista de cursos disponíveis. Exemplo:
http://localhost:8080/api/cursos

Buscar Curso por ID: GET /api/cursos/{id}
Retorna o nome do curso correspondente ao ID informado.Exemplo:
http://localhost:8080/api/cursos/1

Buscar Estudante por Matrícula: GET /api/estudantes/{matricula}
Retorna as informações de um estudante com base na matrícula.Exemplo:
http://localhost:8080/api/estudantes/2024001

Endpoint Criativo – Buscar Estudantes por Curso: GET /api/estudantes/curso/{nomeDoCurso}
Retorna uma lista de estudantes matriculados em um determinado curso. Exemplo:
http://localhost:8080/api/estudantes/curso/Engenharia%20de%20Software


Como executar o projeto: 

1 - Clone o repositório: git clone **https://github.com/isahdcc/sistema-estudantes**

2 - Abra o projeto em uma IDE (IntelliJ, Eclipse, VS Code)

3 - Execute a classe: SistemaEstudantesApplication.java

4 - A aplicação será iniciada em: http://localhost:8080


Nome: Isabelli Heringer Dela Coleta
RA: 20246680. 