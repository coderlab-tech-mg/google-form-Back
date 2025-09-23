package coderlab.googe_form.controller;

import coderlab.googe_form.model.Formulaire;
import coderlab.googe_form.model.FormulaireQuestion;
import coderlab.googe_form.repository.FormulaireRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/formulaire")
@CrossOrigin(origins = "http://localhost:4200")
public class FormulaireController {

    private final FormulaireRepository repository;

    public FormulaireController(FormulaireRepository repository) {
        this.repository = repository;
    }

    @PostMapping("/create")
    public Formulaire create(@RequestBody Formulaire formulaire) {
        return repository.save(formulaire);
    }

    @PutMapping("/{id}/activate")
    public Formulaire activate(@PathVariable UUID id) {
        Formulaire f = repository.findById(id).orElseThrow();
        f.setActive(true);
        return repository.save(f);
    }

    @PutMapping("/{id}/desactivate")
    public Formulaire deactivate(@PathVariable UUID id) {
        Formulaire f = repository.findById(id).orElseThrow();
        f.setActive(false);
        return repository.save(f);
    }

    @GetMapping("/all")
    public List<Formulaire> getAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Formulaire> getById(@PathVariable UUID id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/list")
    public List<Formulaire> getPublicFormulaires() {
        return repository.findByActiveTrue();
    }

}
