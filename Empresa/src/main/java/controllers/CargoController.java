package controllers;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import services.CargoService;

import java.util.List;

@RestController
@RequestMapping("/cargos")
public class CargoController {

    private final services.CargoService service;

    public CargoController(services.CargoService service) {
        this.service = service;
    }

    @GetMapping
    public List<entities.Cargo> findAll() {
        return service.findAll();
    }
}


