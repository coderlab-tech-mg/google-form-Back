package coderlab.googe_form.repository;

import coderlab.googe_form.model.FormulaireQuestion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface FormulaireQuestionRepository extends JpaRepository<FormulaireQuestion, UUID> {
}
