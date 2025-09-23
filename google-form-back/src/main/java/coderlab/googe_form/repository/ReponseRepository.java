package coderlab.googe_form.repository;

import coderlab.googe_form.model.ReponseChaqueQuestion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ReponseRepository extends JpaRepository<ReponseChaqueQuestion, UUID> {
}
