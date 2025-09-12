package coderlab.googe_form.endpoint;

import coderlab.googe_form.model.Formulaire;
import coderlab.googe_form.repository.FormulaireRepository;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/formulaire")
@CrossOrigin(origins = "http://localhost:4200")
public class FormulaireControllerEndPoint {

    private final FormulaireRepository formulaireRepository;

    public FormulaireControllerEndPoint(FormulaireRepository formulaireRepository) {
        this.formulaireRepository = formulaireRepository;
    }

    @GetMapping("/list-active")
    public List<Formulaire> getFormulaires() {
        return formulaireRepository.findByActiveTrue();
    }
}
