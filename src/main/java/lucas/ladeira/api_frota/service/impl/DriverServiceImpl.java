package lucas.ladeira.api_frota.service.impl;


import java.util.NoSuchElementException;

import org.springframework.stereotype.Service;

import lucas.ladeira.api_frota.domain.model.Driver;
import lucas.ladeira.api_frota.domain.repository.DriverRepository;
import lucas.ladeira.api_frota.service.DriverService;

@Service
public class DriverServiceImpl implements DriverService {

    private final DriverRepository driverRepository;

    public DriverServiceImpl(DriverRepository driverRepository){
        this.driverRepository = driverRepository;
    }
    @Override
    public Driver findById(Long id) {
        return driverRepository.findById(id).orElseThrow(NoSuchElementException::new);
    }

    @Override
    public Driver findByName(String name) {
        return driverRepository.findByCnh(name).orElseThrow(NoSuchElementException::new);
    }

    @Override
    public Driver findByCnh(String cnh) {
        return driverRepository.findByCnh(cnh).orElseThrow(NoSuchElementException::new);
    }

    @Override
    public Driver create(Driver driver) {
       if(driverRepository.existsByCpf(driver.getCpf())){
        throw new IllegalArgumentException("Essa CPF já está cadastrado no sistema.");
       }
       return driverRepository.save(driver);
    }
}
