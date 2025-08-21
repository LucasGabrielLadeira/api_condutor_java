package lucas.ladeira.api_frota.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import lucas.ladeira.api_frota.domain.model.Driver;
import lucas.ladeira.api_frota.service.DriverService;

@RestController
@RequestMapping("/driver")
public class DriverController {

    private final DriverService driverService;

    public DriverController(DriverService driverService){
        this.driverService = driverService;
    }

    @PostMapping("/")
    public ResponseEntity<Driver> create(@RequestBody Driver driver) {
        Driver savedDriver = driverService.create(driver);
        return ResponseEntity.ok(savedDriver);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Driver> findById(@PathVariable Long id){
        var driver = driverService.findById(id);
        return ResponseEntity.ok(driver);
    }

    @PostMapping("/find")
    public ResponseEntity<Driver> findDriver(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String cnh) {

        if (name != null) {
            return ResponseEntity.ok(driverService.findByName(name));
        } else if (cnh != null) {
            return ResponseEntity.ok(driverService.findByCnh(cnh));
        } else {
            return ResponseEntity.badRequest().build();
        }
    }

}
