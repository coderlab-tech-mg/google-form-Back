package coderlab.googe_form.controller;

import coderlab.googe_form.model.Reponse;
import coderlab.googe_form.repository.ReponseRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/reponse")
@CrossOrigin(origins = "http://localhost:4200")
public class ReponseController {
    private final ReponseRepository repository;

    public ReponseController(ReponseRepository repository) {
        this.repository = repository;
    }

    @PostMapping("/submit")
    public Reponse submitReponse(@RequestBody Reponse reponse) {
        return repository.save(reponse);
    }
}

