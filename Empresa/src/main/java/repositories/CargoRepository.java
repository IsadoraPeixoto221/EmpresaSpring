package repositories;


import entities.Cargo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CargoRepository extends JpaRepository<entities.Cargo, Long> {
}


