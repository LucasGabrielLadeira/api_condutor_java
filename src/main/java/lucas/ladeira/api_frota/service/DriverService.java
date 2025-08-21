package lucas.ladeira.api_frota.service;

import lucas.ladeira.api_frota.domain.model.Driver;

public interface DriverService {
    Driver findById(Long id);

    Driver findByName(String name);

    Driver findByCnh(String cnh);

    Driver create(Driver driver);
}
