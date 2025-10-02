package coderlab.googe_form.controller;

import coderlab.googe_form.dto.SubmitFormulaireRequest;
import coderlab.googe_form.model.ReponseChaqueQuestion;
import coderlab.googe_form.model.ReponseFormulaireUtilisateur;
import coderlab.googe_form.model.StudentInfo;
import coderlab.googe_form.repository.FormulaireRepository;
import coderlab.googe_form.repository.ReponseFormulaireUtilisateurRepository;
import coderlab.googe_form.repository.StudentInfoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.text.Normalizer;
import java.util.*;

@RestController
@RequestMapping("/reponse")
@CrossOrigin(origins = "http://localhost:4200")
public class ReponseController {

    private final FormulaireRepository formulaireRepository;
    private final ReponseFormulaireUtilisateurRepository reponseFormulaireUtilisateurRepository;
    private final StudentInfoRepository studentInfoRepository;

    public ReponseController(FormulaireRepository formulaireRepository,
                             ReponseFormulaireUtilisateurRepository reponseFormulaireUtilisateurRepository,
                             StudentInfoRepository studentInfoRepository) {
        this.formulaireRepository = formulaireRepository;
        this.reponseFormulaireUtilisateurRepository = reponseFormulaireUtilisateurRepository;
        this.studentInfoRepository = studentInfoRepository;
    }

    @GetMapping("/check-existing-response")
    public ResponseEntity<Boolean> hasAlreadyAnswered(@RequestParam String std, @RequestParam UUID formulaireId) {
        var student = studentInfoRepository.findByStd(std);
        if (student == null) {
            return ResponseEntity.ok(false);
        }

        boolean exists = reponseFormulaireUtilisateurRepository.existsByStudentIdAndFormulaireId(student.getId(), formulaireId);
        return ResponseEntity.ok(exists);
    }

    @GetMapping("/notes/{formulaireId}")
    public List<ReponseFormulaireUtilisateur> getNotes(@PathVariable UUID formulaireId) {
        return reponseFormulaireUtilisateurRepository.findByFormulaireId(formulaireId);
    }

    @PostMapping("/submit")
    public ResponseEntity<Map<String, Object>> submitFormulaire(@RequestBody SubmitFormulaireRequest request) {
        int totalNote = 0;
        var reponseFormulaire = new ReponseFormulaireUtilisateur();
        var formulaire = formulaireRepository.findById(request.getFormulaireId())
                .orElseThrow(() -> new RuntimeException("Formulaire non trouvé"));

        var student = studentInfoRepository.findByStd(request.getStudentInfos().getStd());
        if (student == null) {
            student = new StudentInfo();
            student.setStd(request.getStudentInfos().getStd());
            student.setNom(request.getStudentInfos().getNom());
            student.setPrenom(request.getStudentInfos().getPrenom());
            student = studentInfoRepository.save(student);
        }

        reponseFormulaire.setFormulaire(formulaire);
        reponseFormulaire.setStudent(student);

        var listResponse = request.getReponses().stream().map(rq -> {
            ReponseChaqueQuestion rcq = new ReponseChaqueQuestion();
            rcq.setQuestionId(rq.getQuestionId());

            if (rq.getAnswer() instanceof List) {
                rcq.setReponseUtilisateur(String.join(",", (List<String>) rq.getAnswer()));
            } else {
                rcq.setReponseUtilisateur(rq.getAnswer().toString());
            }
            return rcq;
        }).toList();

        for (ReponseChaqueQuestion rcq : listResponse) {
            var question = formulaire.getQuestions().stream()
                    .filter(q -> q.getId().equals(rcq.getQuestionId()))
                    .findFirst()
                    .orElse(null);

            if (question != null) {
                List<String> correctAnswers = question.getReponsesCorrectes()
                        .stream()
                        .map(this::normalize)
                        .toList();

                List<String> userAnswers = Arrays.stream(rcq.getReponseUtilisateur().split(","))
                        .map(this::normalize)
                        .toList();

                if (new HashSet<>(userAnswers).equals(new HashSet<>(correctAnswers))) {
                    totalNote += question.getNote() != null ? question.getNote() : 0;
                }
            }
        }

        reponseFormulaire.setReponses(listResponse);
        reponseFormulaire.setTotalPoints(totalNote);
        reponseFormulaireUtilisateurRepository.save(reponseFormulaire);

        Map<String, Object> response = new HashMap<>();
        response.put("status", "success");
        response.put("message", "Réponses enregistrées");
        response.put("formulaireId", request.getFormulaireId());

        return ResponseEntity.ok(response);
    }

    private String normalize(String input) {
        if (input == null) return "";
        String result = input.trim().toLowerCase();
        result = Normalizer.normalize(result, Normalizer.Form.NFD);
        result = result.replaceAll("\\p{M}", "");
        return result;
    }
}

