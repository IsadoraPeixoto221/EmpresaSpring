package services;


import entities.Setor;
import org.springframework.stereotype.Service;
import repositories.SetorRepository;

import java.util.List;

@Service
public class SetorService {

    private final repositories.SetorRepository repository;

    public SetorService(repositories.SetorRepository repository) {
        this.repository = repository;
    }

    public List<entities.Setor> findAll() {
        return repository.findAll();
    }
}


