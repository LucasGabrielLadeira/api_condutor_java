package lucas.ladeira.api_frota.domain.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import lucas.ladeira.api_frota.domain.model.Driver;

@Repository
public interface DriverRepository extends JpaRepository<Driver, Long>{

    boolean existsByCpf(String cpf);

    Optional<Driver> findByCnh(String cnh);

    Optional<Driver> findByName(String name);

}
