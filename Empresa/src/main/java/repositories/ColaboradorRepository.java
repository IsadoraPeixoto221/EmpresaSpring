package repositories;


import entities.Colaborador;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ColaboradorRepository extends JpaRepository<entities.Colaborador, Long> {
}


