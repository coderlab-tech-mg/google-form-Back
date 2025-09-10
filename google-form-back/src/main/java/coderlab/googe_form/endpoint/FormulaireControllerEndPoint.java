package coderlab.googe_form.endpoint;

import coderlab.googe_form.model.Formulaire;
import coderlab.googe_form.repository.FormulaireRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/public/formulaire")
public class FormulaireControllerEndPoint {

    private final FormulaireRepository formulaireRepository;

    public FormulaireControllerEndPoint(FormulaireRepository formulaireRepository) {
        this.formulaireRepository = formulaireRepository;
    }

    @GetMapping("/list")
    public List<Formulaire> getPublicFormulaires() {
        return formulaireRepository.findByActiveTrue();
    }
}
