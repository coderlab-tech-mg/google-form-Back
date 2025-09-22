package coderlab.googe_form.repository;

import coderlab.googe_form.model.Formulaire;
import coderlab.googe_form.model.FormulaireQuestion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FormulaireRepository extends JpaRepository<Formulaire, Integer> {
    List<Formulaire> findByActiveTrue();
}