package services;


import entities.Colaborador;
import org.springframework.stereotype.Service;
import repositories.ColaboradorRepository;

import java.util.List;
import java.util.Optional;

@Service
public class ColaboradorService {

    private final repositories.ColaboradorRepository repository;

    public ColaboradorService(repositories.ColaboradorRepository repository) {

        this.repository = repository;
    }

    public List<entities.Colaborador> findAll() {

        return repository.findAll();
    }

    public Optional<entities.Colaborador> findById(Long id) {

        return repository.findById(id);
    }

    public entities.Colaborador create(entities.Colaborador colaborador) {
        return repository.save(colaborador);
    }

    public Optional<entities.Colaborador> update(Long id, entities.Colaborador colaborador) {
        return repository.findById(id).map(existing -> {
            existing.setNome(colaborador.getNome());
            existing.setCpf(colaborador.getCpf());
            existing.setDataNascimento(colaborador.getDataNascimento());
            existing.setCargo(colaborador.getCargo());
            return repository.save(existing);
        });
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}


