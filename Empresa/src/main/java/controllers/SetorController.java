package controllers;



import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import services.SetorService;

import java.util.List;

@RestController
@RequestMapping("/setores")
public class SetorController {

    private final services.SetorService service;

    public SetorController(services.SetorService service) {
        this.service = service;
    }

    @GetMapping
    public List<entities.Setor> findAll() {
        return service.findAll();
    }
}


