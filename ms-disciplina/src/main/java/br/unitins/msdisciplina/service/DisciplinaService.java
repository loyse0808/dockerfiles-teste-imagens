package br.unitins.msdisciplina.service;

import br.unitins.msdisciplina.model.Disciplina;
import br.unitins.msdisciplina.repository.DisciplinaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class DisciplinaService {

    @Autowired
    private DisciplinaRepository repository;

    public List<Disciplina> listar() {
        return repository.findAll(); 
    }

    public Disciplina salvar(Disciplina disciplina) {
        return repository.save(disciplina); 
    }

    public Optional<Disciplina> buscar(Long id) {
        return repository.findById(id); 
    }

    public void excluir(Long id) {
        repository.deleteById(id); 
    }
}