package coderlab.googe_form.repository;

import coderlab.googe_form.model.ReponseFormulaireUtilisateur;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ReponseFormulaireUtilisateurRepository extends JpaRepository<ReponseFormulaireUtilisateur, UUID> {
    boolean existsByStudentIdAndFormulaireId(UUID studentId, UUID formulaireId);
    List<ReponseFormulaireUtilisateur> findByFormulaireId(UUID formulaireId);
}
