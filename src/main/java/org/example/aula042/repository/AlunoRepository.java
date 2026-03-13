package org.example.aula042.repository;

import org.example.aula042.model.Aluno;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class AlunoRepository {
    private final Map<Long, Aluno> alunos = new LinkedHashMap<>();
    private long nextId = 1L;

    public AlunoRepository(){
        Aluno a1 = new Aluno(null,  "Lucas Lessa", "lucas@gmail.com", 23, "Eng. Software");
        save(a1);

        Aluno a2 = new Aluno(null, "Nicolas Fonseca", "nicolas@gmail.com", 19, "Eng. Software");
        save(a2);

        Aluno a3 = new Aluno(null, "Enzo Fenner", "enzo@gmail.com", 19, "Eng. Software");
        save(a3);
    }

    public Aluno save(Aluno aluno){
        if(aluno.getId() == null){
            aluno.setId(nextId++);
        }
        alunos.put(aluno.getId(), aluno);
        return aluno;
    }

    public List<Aluno> findAll() {
        return new ArrayList<>(alunos.values());
    }

    public Optional<Aluno> findById(Long id) {
        return Optional.ofNullable(alunos.get(id));
    }

    public void deleteById(Long id) {
        alunos.remove(id);
    }

    public Aluno update(Long id, Aluno novosDados) {
        Aluno existente = alunos.get(id);
        if (existente != null) {
            existente.setNome(novosDados.getNome());
            existente.setEmail(novosDados.getEmail());
            existente.setIdade(novosDados.getIdade());
            existente.setCurso(novosDados.getCurso());
            alunos.put(id, existente);
        }
        return existente;
    }

}
