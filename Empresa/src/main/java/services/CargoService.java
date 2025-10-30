package services;


import entities.Cargo;
import org.springframework.stereotype.Service;
import repositories.CargoRepository;

import java.util.List;

@Service
public class CargoService {

    private final repositories.CargoRepository repository;

    public CargoService(repositories.CargoRepository repository) {
        this.repository = repository;
    }

    public List<Cargo> findAll() {
        return repository.findAll();
    }
}


