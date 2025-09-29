package coderlab.googe_form.controller;

import coderlab.googe_form.model.Formulaire;
import coderlab.googe_form.model.FormulaireQuestion;
import coderlab.googe_form.repository.FormulaireQuestionRepository;
import coderlab.googe_form.repository.FormulaireRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/formulaire")
@CrossOrigin(origins = "http://localhost:4200")
public class FormulaireController {

    private final FormulaireRepository repository;
    private final FormulaireQuestionRepository questionRepository;

    public FormulaireController(FormulaireRepository repository ,  FormulaireQuestionRepository questionRepository) {
        this.repository = repository;
        this.questionRepository = questionRepository;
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

    @PostMapping("/import-csv")
    public ResponseEntity<String> importCsv(
            @RequestParam("file") MultipartFile file,
            @RequestParam("formulaireId") UUID formulaireId) {

        if (file.isEmpty()) {
            return ResponseEntity.badRequest().body("Fichier vide");
        }
        var formulaire = repository.findById(formulaireId)
                .orElseThrow(() -> new RuntimeException("Formulaire non trouvé"));
        try (BufferedReader br = new BufferedReader(new InputStreamReader(file.getInputStream()))) {
            String line;
            boolean firstLine = true;
            while ((line = br.readLine()) != null) {
                if (firstLine) {
                    firstLine = false;
                    continue;
                }

                String[] columns = line.split(",");
                String questionText = columns[0].trim();
                int points = Integer.parseInt(columns[1].trim());
                String type = columns[2].trim();

                List<String> options = new ArrayList<>();
                List<Boolean> reponsesCorrectes = new ArrayList<>();

                for (int i = 3; i < columns.length; i += 2) {
                    String option = columns[i].trim();
                    if (!option.isEmpty()) {
                        options.add(option);

                        if (i + 1 < columns.length) {
                            boolean correct = Boolean.parseBoolean(columns[i + 1].trim());
                            reponsesCorrectes.add(correct);
                        } else {
                            reponsesCorrectes.add(false);
                        }
                    }
                }

                FormulaireQuestion question = new FormulaireQuestion();
                question.setQuestionText(questionText);
                question.setType(type);
                question.setNote(points);
                question.setOptions(options);
                question.setReponsesCorrectes(reponsesCorrectes);
                question.setFormulaire(formulaire);

                questionRepository.save(question);
            }
            return ResponseEntity.ok("Questions importées avec succès");

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erreur lors de l'importation du CSV");
        }
    }

}
