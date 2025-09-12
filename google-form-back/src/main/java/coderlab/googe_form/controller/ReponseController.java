package coderlab.googe_form.controller;

import coderlab.googe_form.dto.SubmitFormulaireRequest;
import coderlab.googe_form.model.ReponseChaqueQuestion;
import coderlab.googe_form.model.ReponseFormulaireUtilisateur;
import coderlab.googe_form.repository.FormulaireRepository;
import coderlab.googe_form.repository.ReponseFormulaireUtilisateurRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/reponse")
@CrossOrigin(origins = "http://localhost:4200")
public class ReponseController {

    private final FormulaireRepository formulaireRepository;
    private final ReponseFormulaireUtilisateurRepository reponseFormulaireUtilisateurRepository;

    public ReponseController(FormulaireRepository formulaireRepository,
                             ReponseFormulaireUtilisateurRepository reponseFormulaireUtilisateurRepository) {
        this.formulaireRepository = formulaireRepository;
        this.reponseFormulaireUtilisateurRepository = reponseFormulaireUtilisateurRepository;
    }

    @PostMapping("/submit")
    public ResponseEntity<Map<String, Object>> submitFormulaire(@RequestBody SubmitFormulaireRequest request) {
        var reponseFormulaire = new ReponseFormulaireUtilisateur();

        var formulaire = formulaireRepository.findById(request.getFormulaireId())
                .orElseThrow(() -> new RuntimeException("Formulaire non trouvé"));

        reponseFormulaire.setFormulaire(formulaire);

        var listeReponses = request.getReponses().stream().map(rq -> {
            ReponseChaqueQuestion rcq = new ReponseChaqueQuestion();
            rcq.setQuestionId(rq.getQuestionId());

            if (rq.getAnswer() instanceof List) {
                rcq.setReponseUtilisateur(String.join(",", (List<String>) rq.getAnswer()));
            } else {
                rcq.setReponseUtilisateur(rq.getAnswer().toString());
            }
            return rcq;
        }).toList();

        reponseFormulaire.setReponses(listeReponses);
        reponseFormulaireUtilisateurRepository.save(reponseFormulaire);

        Map<String, Object> response = new HashMap<>();
        response.put("status", "success");
        response.put("message", "Réponses enregistrées");
        response.put("formulaireId", request.getFormulaireId());

        return ResponseEntity.ok(response);
    }


}

