

import java.time.LocalDate;
import java.util.Arrays;

import entities.Cargo;
import entities.Colaborador;
import entities.Setor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;


import repositories.CargoRepository;
import repositories.ColaboradorRepository;
import repositories.SetorRepository;

@Configuration
@Profile("test")
public class EmpresaTestConfig {

    @Bean
    CommandLineRunner seedEmpresaData(repositories.SetorRepository setorRepository,
                                      repositories.CargoRepository cargoRepository,
                                      repositories.ColaboradorRepository colaboradorRepository) {
        return args -> {
            if (!setorRepository.findAll().isEmpty()) {
                return; // avoid duplicate seeding when tests rerun
            }

            Setor s1 = new Setor(null, "Comercial");
            Setor s2 = new Setor(null, "Administrativo");
            Setor s3 = new Setor(null, "Financeiro");
            setorRepository.saveAll(Arrays.asList(s1, s2, s3));

            Cargo c1 = new Cargo(null, "Representante Comercial", "Vendedor externo", s1);
            Cargo c2 = new Cargo(null, "Gerente Geral", "Gerencia equipe de todos os setores", s2);
            Cargo c3 = new Cargo(null, "Gerente Financeiro", "Gerencia finanças da empresa", s3);
            cargoRepository.saveAll(Arrays.asList(c1, c2, c3));

            Colaborador col1 = new Colaborador(null, "João Freitas", "235.541.486-58", LocalDate.parse("1987-01-26"), c1);
            Colaborador col2 = new Colaborador(null, "Patrícia Almeida", "147.963.258-65", LocalDate.parse("1983-06-14"), c2);
            Colaborador col3 = new Colaborador(null, "Suzane Gonçalves", "596.254.002-90", LocalDate.parse("1992-12-28"), c3);
            colaboradorRepository.saveAll(Arrays.asList(col1, col2, col3));
        };
    }
}


