package org.example.aula042.service;

import org.example.aula042.model.Aluno;
import org.example.aula042.repository.AlunoRepository;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;


@Service
public class AlunoService {
    private final AlunoRepository alunoRepository;
    public AlunoService(AlunoRepository alunoRepository) {
        this.alunoRepository = alunoRepository;
    }

    public Aluno salvar(Aluno aluno) {return alunoRepository.save(aluno);}

    public List<Aluno> listarTodos(){ return alunoRepository.findAll();}

    public Optional<Aluno> buscarPorID(Long id) {return alunoRepository.findById(id);}

    public Aluno atualizar(Long id, Aluno novosDados) {
        return alunoRepository.update(id, novosDados);
    }

    public void deletarPorId(Long id) {
        alunoRepository.deleteById(id);
    }
}
