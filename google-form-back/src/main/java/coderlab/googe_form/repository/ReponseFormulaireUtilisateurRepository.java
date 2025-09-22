package coderlab.googe_form.repository;

import coderlab.googe_form.model.ReponseFormulaireUtilisateur;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReponseFormulaireUtilisateurRepository extends JpaRepository<ReponseFormulaireUtilisateur, Integer> {
    boolean existsByStudentIdAndFormulaireId(int id, int formulaireId);
    List<ReponseFormulaireUtilisateur> findByFormulaireId(int formulaireId);
}
